"""Shared pipeline for the Crooked Water creature sources.

Each mob script (punt.py, hemstitch.py, ...) defines its box model, its paint and its keyframe clips. This module turns
one spec into every output: the editable Blockbench project, the PNG sheets, the Java layer plus animation class used
by the mod, a Bedrock geometry/animation pair for the style checks, and offline renders.

Model space is Minecraft's ModelPart space: 16 units per block, +y down, the front toward -z, ground at y 24,
rotations in radians on parts. Clip values are degrees (rotation), pixels (position, +y down) and factors (scale),
added to the rest pose exactly as the game's KeyframeAnimations does.
"""
import base64
import io
import json
import math
import os
import sys
import uuid

sys.path.insert(0, "../_toolkit/boxmodel")
sys.path.insert(0, "../_toolkit/paintbox")
sys.path.insert(0, "../_toolkit/mobstyle")
import numpy as np  # noqa: E402
from PIL import Image  # noqa: E402
import boxrender as br  # noqa: E402
import engine as pb  # noqa: E402
import export as pbexport  # noqa: E402
from modelspec import Model  # noqa: E402,F401

HERE = os.path.dirname(os.path.abspath(__file__))
MOD = os.path.normpath(os.path.join(HERE, "..", ".."))
ART = os.path.join(MOD, "art")
JAVA_DIR = os.path.join(MOD, "src", "main", "java", "com", "oculifelis", "crookedwater")
TEX_DIR = os.path.join(MOD, "src", "main", "resources", "assets", "crooked_water", "textures", "entity")
PACKAGE = "com.oculifelis.crookedwater"
NS = uuid.UUID("6f1c2b8e-7a51-4c1e-9f0b-3d6a1e2c4b70")


# ------------------------------------------------------------------ colour
def hx(s):
    return tuple(int(s[i:i + 2], 16) for i in (1, 3, 5))


def ramp9(*anchors):
    """9-step ramp through the given hex anchors (dark to light), spaced evenly."""
    cols = [np.array(hx(a), float) for a in anchors]
    out = []
    for i in range(9):
        f = i / 8 * (len(cols) - 1)
        k = min(int(f), len(cols) - 2)
        t = f - k
        out.append(tuple(int(round(v)) for v in cols[k] * (1 - t) + cols[k + 1] * t))
    return out


def lv_col(lv, R, fi=None, raw=False):
    return pb.shade(lv, R, fi, raw)


def noise(P, sc, seed):
    return pb.vnoise(P[0], P[1], P[2], sc, seed)


def hsh(*a):
    return pb.h(*a)


# ------------------------------------------------------------------ painting
class Paint:
    """Paints a packed model. texel(t) returns an (r, g, b) colour, or None to cut the texel out (planes)."""

    def __init__(self, m, texel, ao_skip=("plane", "eye")):
        self.cut = []

        def wrap(t):
            col = texel(t)
            if col is None:
                self.cut.append(tuple(pb.CUR.tex))
                return (0, 0, 0)
            return col

        base, glow = pb.paint(m, wrap, plane=None, ao_skip=ao_skip, plane_mat="__none__")
        for u, v in self.cut:
            base[v, u] = (0, 0, 0, 0)
        self.base, self.glow = base, glow


def axis_long(c):
    s = c.size
    return max(range(3), key=lambda i: s[i])


def member(t, R, seed=1, base=3.6, rim=True, mot=0.7):
    """Rounded member: key light by face, lit upper rim, dark lower rim, broad mottle, cracks."""
    lv = base + 0.45 * t.up + mot * pb.mottle(t.P, seed)
    if rim and t.fi >= 2:
        if t.edge_top:
            lv += 0.9
        elif t.edge_bot:
            lv -= 1.0
    if t.fi in (2, 3, 4, 5):
        _, _, side, _, _ = pb.form(t.c, t.P, t.fi)
        lv -= 0.7 * side * side
    return lv_col(lv, R, t.fi)


# ------------------------------------------------------------------ clips
CAT, LIN = "catmullrom", "linear"


class Clip:
    """Keyframe clip in model space (see module doc). tracks[bone][ch] = [(time, (x, y, z), interp)]."""

    def __init__(self, name, length, loop=True, blend=6):
        self.name, self.length, self.loop, self.blend = name, float(length), loop, blend
        self.tracks = {}

    def key(self, bone, ch, keys, interp=CAT):
        tr = self.tracks.setdefault(bone, {}).setdefault(ch, [])
        for k in keys:
            t, v = k[0], k[1]
            tr.append((round(float(t), 4), tuple(float(x) for x in v), k[2] if len(k) > 2 else interp))
        tr.sort(key=lambda k: k[0])
        # drop duplicate times (keep the last)
        ded = []
        for k in tr:
            if ded and abs(ded[-1][0] - k[0]) < 1e-6:
                ded[-1] = k
            else:
                ded.append(k)
        self.tracks[bone][ch] = ded
        return self

    def wave(self, bone, ch, axis, amp, cycles=1, phase=0.0, offset=0.0, per_cycle=8):
        """offset + amp * cos(360 * cycles * t / length + phase) on one axis, sampled into looping keys."""
        n = max(int(per_cycle * cycles), 4)
        old = {k[0]: list(k[1]) for k in self.tracks.get(bone, {}).get(ch, [])}
        times = sorted(set([round(self.length * i / n, 4) for i in range(n + 1)]) | set(old))
        keys = []
        for tt in times:
            base = old.get(tt)
            if base is None:
                base = list(self._sample_ch(bone, ch, tt)) if old else ([1.0, 1.0, 1.0] if ch == "scale" else [0.0, 0.0, 0.0])
            base[axis] += offset + amp * math.cos(math.radians(360 * cycles * tt / self.length + phase))
            keys.append((tt, tuple(base)))
        self.tracks.setdefault(bone, {})[ch] = []
        return self.key(bone, ch, keys)

    def _sample_ch(self, bone, ch, t):
        ks = self.tracks.get(bone, {}).get(ch)
        if not ks:
            return (1.0, 1.0, 1.0) if ch == "scale" else (0.0, 0.0, 0.0)
        return _interp(ks, t)

    def sample(self, t):
        """{bone: {ch: (x, y, z)}} at time t in seconds, with the game's looping / holding rule."""
        if self.loop:
            t = t % self.length if self.length > 0 else 0
        out = {}
        for b, chs in self.tracks.items():
            out[b] = {ch: _interp(ks, t) for ch, ks in chs.items()}
        return out


def _interp(ks, t):
    """KeyframeAnimations.animate: last key at or before t, next key, the next key's interpolation."""
    i = 0
    for k, kk in enumerate(ks):
        if kk[0] <= t:
            i = k
    j = min(len(ks) - 1, i + 1)
    a, b = ks[i], ks[j]
    alpha = (t - a[0]) / (b[0] - a[0]) if b[0] != a[0] else 0.0
    alpha = min(max(alpha, 0.0), 1.0) if t >= a[0] else 0.0
    if b[2] == LIN:
        return tuple(a[1][x] + (b[1][x] - a[1][x]) * alpha for x in range(3))
    p0 = ks[max(0, i - 1)][1]
    p3 = ks[min(len(ks) - 1, j + 1)][1]
    out = []
    for x in range(3):
        q0, q1, q2, q3 = p0[x], a[1][x], b[1][x], p3[x]
        aa = alpha
        out.append(0.5 * (2 * q1 + (-q0 + q2) * aa + (2 * q0 - 5 * q1 + 4 * q2 - q3) * aa * aa
                          + (-q0 + 3 * q1 - 3 * q2 + q3) * aa * aa * aa))
    return tuple(out)


def pose_of(m, layers, vis=None):
    """boxrender Pose from [(clip, time_s, weight)] layers, plus {part: visible}."""
    ps = br.Pose(m)
    for clip, t, w in layers:
        if clip is None or w <= 0:
            continue
        for b, chs in clip.sample(t).items():
            if b not in ps.index:
                continue
            for ch, v in chs.items():
                if ch == "rot":
                    ps.rot_(b, *(math.radians(x) * w for x in v))
                elif ch == "pos":
                    ps.move_(b, *(x * w for x in v))
                elif ch == "scale":
                    i = ps.index[b]
                    ps.scl[i] += np.array([(x - 1) * w for x in v])
    for k, v in (vis or {}).items():
        if v:
            ps.visible_(k, True)
            continue
        hide = {k}
        for p in m.parts:   # a hidden part hides its children, as ModelPart.visible does
            if p.parent in hide:
                hide.add(p.name)
        for n in hide:
            ps.visible_(n, False)
    return ps


# ------------------------------------------------------------------ Java
def _f(v):
    return pbexport._f(v)


def java_rig(m, clips, cls, note):
    src = pbexport.java(m, PACKAGE, cls, note)
    src = src.replace("public final class", "final class")
    imports = ("import net.minecraft.client.animation.AnimationChannel;\n"
               "import net.minecraft.client.animation.AnimationDefinition;\n"
               "import net.minecraft.client.animation.Keyframe;\n"
               "import net.minecraft.client.animation.KeyframeAnimations;\n")
    src = src.replace("import net.minecraft.client.model.geom.PartPose;", imports + "import net.minecraft.client.model.geom.PartPose;")
    src = src.replace("/** Written by", "/** Box layer and keyframe clips for the mob. Written by")
    body = []
    for c in clips:
        body.append("    static final AnimationDefinition %s = %s();" % (c.name.upper(), c.name))
    body.append("")
    for c in clips:
        body.append("    private static AnimationDefinition %s() {" % c.name)
        body.append("        return AnimationDefinition.Builder.withLength(%s)%s" % (_f(c.length), ".looping()" if c.loop else ""))
        for b, chs in c.tracks.items():
            for ch, ks in chs.items():
                tgt = {"rot": "ROTATION", "pos": "POSITION", "scale": "SCALE"}[ch]
                rows = []
                for t, v, ip in ks:
                    if ch == "rot":
                        vec = "KeyframeAnimations.degreeVec(%s, %s, %s)" % tuple(_f(x) for x in v)
                    elif ch == "pos":
                        vec = "KeyframeAnimations.posVec(%s, %s, %s)" % (_f(v[0]), _f(-v[1]), _f(v[2]))
                    else:
                        vec = "KeyframeAnimations.scaleVec(%s, %s, %s)" % tuple(_f(x) for x in v)
                    rows.append("                new Keyframe(%s, %s, AnimationChannel.Interpolations.%s)" % (
                        _f(t), vec, "CATMULLROM" if ip == CAT else "LINEAR"))
                body.append("            .addAnimation(\"%s\", new AnimationChannel(AnimationChannel.Targets.%s,\n%s))" % (
                    b, tgt, ",\n".join(rows)))
        body.append("            .build();")
        body.append("    }")
        body.append("")
    marker = "    private %s() {" % cls
    src = src.replace(marker, "\n".join(body) + "\n" + marker)
    src = src.replace("public static LayerDefinition create()", "static LayerDefinition create()")
    return src


# ------------------------------------------------------------------ Blockbench project
def _uid(*parts):
    return str(uuid.uuid5(NS, "/".join(str(p) for p in parts)))


def _png64(arr):
    buf = io.BytesIO()
    Image.fromarray(arr, "RGBA").save(buf, "PNG")
    return "data:image/png;base64," + base64.b64encode(buf.getvalue()).decode()


def _abs_pivots(m):
    out = {}
    for p in m.parts:
        base = out.get(p.parent, (0.0, 0.0, 0.0)) if p.parent else (0.0, 0.0, 0.0)
        out[p.name] = tuple(base[i] + p.pivot[i] for i in range(3))
    return out


def bbmodel(m, textures, clips, path, name):
    """Blockbench 4 'Modded Entity' project with box UV: bones, cubes, every sheet embedded, every clip."""
    P = _abs_pivots(m)
    elements, groups = [], {}
    r4 = lambda v: round(v, 4)  # noqa: E731
    for p in m.parts:
        Pp = P[p.name]
        g = {"name": p.name, "origin": [r4(-Pp[0]), r4(24 - Pp[1]), r4(Pp[2])], "color": 0,
             "uuid": _uid(name, "bone", p.name), "export": True, "mirror_uv": False, "isOpen": False,
             "locked": False, "visibility": True, "autouv": 0, "children": []}
        if any(abs(v) > 1e-6 for v in p.rot):
            g["rotation"] = [r4(-math.degrees(p.rot[0])), r4(-math.degrees(p.rot[1])), r4(math.degrees(p.rot[2]))]
        groups[p.name] = g
        for ci, c in enumerate(p.cubes):
            ax, ay, az = (c.origin[i] + Pp[i] for i in range(3))
            sx, sy, sz = c.size
            u, v = c.u, c.v
            w, h, d = sx, sy, sz
            faces = {
                "north": [u + d, v + d, u + d + w, v + d + h], "east": [u, v + d, u + d, v + d + h],
                "south": [u + 2 * d + w, v + d, u + 2 * d + 2 * w, v + d + h], "west": [u + d + w, v + d, u + 2 * d + w, v + d + h],
                "up": [u + d + w, v + d, u + d, v], "down": [u + d + 2 * w, v, u + d + w, v + d]}
            el = {"name": "%s_%d" % (p.name, ci), "box_uv": True, "rescale": False, "locked": False,
                  "render_order": "default", "allow_mirror_modeling": True,
                  "from": [r4(-(ax + sx)), r4(24 - (ay + sy)), r4(az)], "to": [r4(-ax), r4(24 - ay), r4(az + sz)],
                  "autouv": 0, "color": 0, "inflate": c.inflate, "mirror_uv": bool(c.mirror),
                  "origin": [r4(-Pp[0]), r4(24 - Pp[1]), r4(Pp[2])], "uv_offset": [u, v],
                  "faces": {k: {"uv": fv, "texture": 0} for k, fv in faces.items()},
                  "type": "cube", "uuid": _uid(name, "cube", p.name, ci)}
            elements.append(el)
            g["children"].append(el["uuid"])
    roots = []
    for p in m.parts:
        if p.parent:
            groups[p.parent]["children"].append(groups[p.name])
        else:
            roots.append(groups[p.name])
    tex = []
    for i, (tname, arr) in enumerate(textures):
        tex.append({"path": "", "name": tname + ".png", "folder": "entity", "namespace": "crooked_water", "id": str(i),
                    "width": m.tex_w, "height": m.tex_h, "uv_width": m.tex_w, "uv_height": m.tex_h, "particle": i == 0,
                    "use_as_default": i == 0, "layers_enabled": False, "sync_to_project": "", "render_mode": "default",
                    "render_sides": "auto", "frame_time": 1, "frame_order_type": "loop", "frame_order": "",
                    "frame_interpolate": False, "visible": True, "internal": True, "saved": True,
                    "uuid": _uid(name, "tex", tname),
                    "relative_path": "../../src/main/resources/assets/crooked_water/textures/entity/%s.png" % tname,
                    "source": _png64(arr)})
    anims = []
    for c in clips:
        animators = {}
        for b, chs in c.tracks.items():
            kfs = []
            for ch, ks in chs.items():
                chn = {"rot": "rotation", "pos": "position", "scale": "scale"}[ch]
                for ki, (t, v, ip) in enumerate(ks):
                    if ch == "rot":
                        x, y, z = -v[0], -v[1], v[2]
                    elif ch == "pos":
                        x, y, z = -v[0], -v[1], v[2]
                    else:
                        x, y, z = v
                    kfs.append({"channel": chn, "data_points": [{"x": r4(x), "y": r4(y), "z": r4(z)}],
                                "uuid": _uid(name, c.name, b, ch, ki), "time": t, "color": -1, "interpolation": ip})
            animators[_uid(name, "bone", b)] = {"name": b, "type": "bone", "keyframes": kfs}
        anims.append({"uuid": _uid(name, "anim", c.name), "name": "animation.%s.%s" % (name, c.name),
                      "loop": "loop" if c.loop else "hold", "override": False, "length": c.length, "snapping": 20,
                      "selected": False, "anim_time_update": "", "blend_weight": "", "start_delay": "", "loop_delay": "",
                      "animators": animators})
    doc = {"meta": {"format_version": "4.10", "model_format": "modded_entity", "box_uv": True},
           "name": name, "model_identifier": name, "modded_entity_entity_class": "", "modded_entity_version": "Mojmaps",
           "modded_entity_flip_y": True, "visible_box": [1, 1, 0], "variable_placeholders": "",
           "variable_placeholder_buttons": [], "timeline_setups": [], "unhandled_root_fields": {},
           "resolution": {"width": m.tex_w, "height": m.tex_h}, "elements": elements, "outliner": roots,
           "textures": tex, "animations": anims}
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(doc, f, indent=1)
    return path


def bedrock_anims(clips, name, path):
    out = {}
    for c in clips:
        bones = {}
        for b, chs in c.tracks.items():
            jb = {}
            for ch, ks in chs.items():
                chn = {"rot": "rotation", "pos": "position", "scale": "scale"}[ch]
                d = {}
                for t, v, ip in ks:
                    if ch in ("rot", "pos"):
                        vv = [-v[0], -v[1], v[2]]
                    else:
                        vv = list(v)
                    d["%g" % t] = [round(x, 4) for x in vv]
                jb[chn] = d
            bones[b] = jb
        out["animation.%s.%s" % (name, c.name)] = {"loop": c.loop, "animation_length": c.length, "bones": bones}
    with open(path, "w", encoding="utf-8") as f:
        json.dump({"format_version": "1.8.0", "animations": out}, f, indent=1)
    return path


# ------------------------------------------------------------------ renders
BG = (34, 38, 36, 255)


def player_model():
    """Vanilla-size player block-out (feet at y 24), bones as the vanilla humanoid."""
    m = Model("player", 64, 64)
    m.part("p", None, (0, 0, 0))
    m.part("head", "p", (0, 0, 0))
    m.cube("head", (-4, -8, -4), (8, 8, 8), "x")
    m.part("torso", "p", (0, 0, 0))
    m.cube("torso", (-4, 0, -2), (8, 12, 4), "x")
    for n, x, o in (("arm_r", -5, -3), ("arm_l", 5, -1)):
        m.part(n, "p", (x, 2, 0))
        m.cube(n, (o, -2, -2), (4, 12, 4), "x")
    for n, x in (("leg_r", -1.9), ("leg_l", 1.9)):
        m.part(n, "p", (x, 12, 0))
        m.cube(n, (-2, 0, -2), (4, 12, 4), "x")
    return m


def sit_pose(pm):
    """Vanilla riding pose: legs forward and splayed, arms forward."""
    ps = br.Pose(pm)
    ps.rot_("leg_r", -1.4137, 0.3142, 0.0785)
    ps.rot_("leg_l", -1.4137, -0.3142, -0.0785)
    ps.rot_("arm_r", -0.6283, 0, 0)
    ps.rot_("arm_l", -0.6283, 0, 0)
    return ps


def solid_tex(col, n=64):
    return np.full((n, n, 4), (*col, 255), np.uint8)


def boat_model():
    """Plain vanilla-size boat block-out (no vanilla pixels) for the scale lineup."""
    m = Model("boat", 64, 64)
    m.part("b", None, (0, 0, 0))
    m.cube("b", (-14, 19, -8), (28, 3, 16), "x")
    m.cube("b", (-15, 13, -9), (2, 7, 18), "x")
    m.cube("b", (13, 13, -9), (2, 7, 18), "x")
    m.cube("b", (-13, 13, -9), (26, 7, 2), "x")
    m.cube("b", (-13, 13, 7), (26, 7, 2), "x")
    return m


def shot(items, yaw=-35, pitch=14, px=6, size=(560, 460), ground=None, water=None, bg=BG):
    """items: [(model, tex, pose, (dx, dy, dz) offset in model units)]. water: (model_y, rgba) lays a translucent
    surface at that model y (24 = ground); parts under it are tinted. ground: pixel row of model y 24."""
    gy = ground if ground is not None else size[1] - 60
    view = br.view_matrix(yaw, pitch)
    g = view @ np.array([0.0, 24.0, 0.0])
    org0 = np.array([size[0] / 2.0, gy + g[1] * px])

    def draw(cv, extra=()):
        for m, tex, pose, off in list(items) + list(extra):
            ov = view @ np.array(off, float)
            br.render(cv, m, tex, None, pose or br.Pose(m), view, px, (org0[0] + ov[0] * px, org0[1] - ov[1] * px),
                      cull=m.name != "water")

    cv = br.Canvas(*size, background=bg)
    draw(cv)
    img = cv.image()
    if water is not None:
        wy, col = water[:2]
        half = water[2] if len(water) > 2 else 44
        wm = Model("water", 16, 16)
        wm.part("w", None, (0, 0, 0))
        wm.cube("w", (-half, wy, -half), (2 * half, 0, 2 * half), "x")
        wt = np.full((16, 16, 4), (255, 0, 255, 255), np.uint8)
        cv2 = br.Canvas(*size, background=(0, 0, 0, 0))
        draw(cv2, [(wm, wt, None, (0, 0, 0))])
        a = np.array(img).astype(float)
        b = np.array(cv2.image()).astype(float)
        is_w = ((b[..., 1] < 0.25 * b[..., 0]) & (b[..., 0] > 40) & (np.abs(b[..., 0] - b[..., 2]) < 0.2 * b[..., 0] + 6)
                & (b[..., 3] > 0))
        wc = np.array(col[:3], float)
        k = col[3] / 255.0
        a[is_w, :3] = a[is_w, :3] * (1 - k) + wc * k
        edge = is_w & ~np.roll(is_w, 1, 0)
        a[edge, :3] = a[edge, :3] * 0.45 + np.array([206, 218, 200]) * 0.55
        a[is_w, 3] = 255
        img = Image.fromarray(np.clip(a, 0, 255).astype(np.uint8), "RGBA")
    return img


def label(img, text, xy=(8, 6), col=(232, 226, 210)):
    from PIL import ImageDraw
    d = ImageDraw.Draw(img)
    d.text(xy, text, fill=col)
    return img


def save_png(arr, path):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    Image.fromarray(arr, "RGBA").save(path)
    return path


# ------------------------------------------------------------------ building by joints
def rotzyx(r):
    return br._rot_zyx(*r)


def euler_zyx(R):
    y = math.asin(max(-1.0, min(1.0, -R[2, 0])))
    if abs(math.cos(y)) > 1e-6:
        x = math.atan2(R[2, 1], R[2, 2])
        z = math.atan2(R[1, 0], R[0, 0])
    else:
        x = math.atan2(-R[1, 2], R[1, 1])
        z = 0.0
    return (x, y, z)


class Rig:
    """modelspec.Model plus each bone's rest world transform, so bones can be placed and aimed in world space."""

    def __init__(self, name, tw, th):
        self.m = Model(name, tw, th)
        self.W = {}

    def bone(self, name, parent=None, at=(0, 0, 0), rot=(0, 0, 0), world_rot=None, local=False):
        """at: world point of the pivot (or parent-local if local=True). rot: local Euler, or world_rot: 3x3."""
        Rp, Tp = self.W[parent] if parent else (np.eye(3), np.zeros(3))
        at = np.array(at, float)
        if local:
            lp = at
            at = Rp @ at + Tp
        else:
            lp = Rp.T @ (at - Tp)
        if world_rot is not None:
            rot = euler_zyx(Rp.T @ world_rot)
        Rw = Rp @ rotzyx(rot)
        self.m.part(name, parent, tuple(float(round(v, 4)) for v in lp), tuple(float(round(v, 5)) for v in rot))
        self.W[name] = (Rw, at)
        return name

    def seg(self, name, parent, A, B, w, d, mat, xref=(1, 0, 0), extra=0, inflate=0.0, motif=None):
        """Bone at world A whose +y points at world B, with one w x L x d box along it. Returns the box."""
        A, B = np.array(A, float), np.array(B, float)
        dv = B - A
        L = float(np.linalg.norm(dv))
        y = dv / L
        xr = np.array(xref, float)
        x = xr - np.dot(xr, y) * y
        if np.linalg.norm(x) < 1e-6:
            x = np.array([0.0, 0.0, 1.0]) - y[2] * y
        x /= np.linalg.norm(x)
        z = np.cross(x, y)
        R = np.stack([x, y, z], axis=1)
        self.bone(name, parent, A, world_rot=R)
        n = max(1, int(round(L + extra)))
        return self.m.cube(name, (-w / 2, 0, -d / 2), (w, n, d), mat, inflate=inflate, motif=motif)

    def cube(self, part, origin, size, mat, **kw):
        return self.m.cube(part, origin, size, mat, **kw)

    def world(self, name, p):
        R, T = self.W[name]
        return R @ np.array(p, float) + T
