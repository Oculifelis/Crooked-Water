"""Kilnmouth: a squat orange river amphibian that shapes clay cups on a shelf and fires them in its throat.

States (RiverMob pose stage): 0-3 idle with that many wet cups, 4 firing (throat swells), 5 final firing (hot red
throat), 6-8 dawn quarter-turn of (stage - 5) cups. Cups cup0..cup2 sit on the shelf in front of the face.
"""
import numpy as np
import cwkit as K
from cwkit import Clip, Rig

NAME, CLS = "kilnmouth", "KilnmouthRig"
TEX_W, TEX_H = 128, 64

CUP_Z = -13.5
CUPS = ((-5, 3, 3, 3), (0, 3, 4, 3), (5, 4, 3, 4))      # x, width, height, depth: three hand-made sizes


def build():
    r = Rig(NAME, TEX_W, TEX_H)
    r.bone("root", None, (0, 24, 0))
    # --- body: a low barrel tipped forward, the haunches folded beside it
    r.bone("body", "root", (0, 19, 2))
    r.cube("body", (-5, -3.5, -3), (10, 7, 9), "hide")              # trunk y 15.5..22.5, z -1..8
    r.cube("body", (-4, -4.5, -2), (8, 1, 7), "hide")               # back ridge
    r.cube("body", (-4, 3.5, -2), (8, 1, 7), "belly")               # belly plate
    r.bone("chest", "body", (0, 18.5, -1), rot=(-0.28, 0, 0))
    r.cube("chest", (-4.5, -3, -4), (9, 7, 4), "hide")
    r.cube("chest", (-3.5, 3.5, -3.5), (7, 1, 3), "belly")
    # --- head: wide and flat, cheek planes swept back, eyes on top
    r.bone("head", "chest", (0, 16.5, -4.5))
    r.cube("head", (-5, -2.5, -6), (10, 4, 7), "skull")
    r.cube("head", (-4, -3.5, -5), (8, 1, 5), "skull")              # brow
    r.cube("head", (-3, -1.5, -7), (6, 3, 1), "snout")
    for side, sx in (("l", -1), ("r", 1)):
        r.bone("cheek_" + side, "head", (5 * sx, 17, -5.5), rot=(0, 0.42 * sx, -0.18 * sx))
        r.cube("cheek_" + side, (-1 if sx < 0 else 0, -2, 0), (1, 4, 6), "cheek")
        r.bone("eye_" + side, "head", (3 * sx, 13.5, -3.5))
        r.cube("eye_" + side, (-1, -1.5, -1), (2, 2, 2), "eye")
    r.bone("teeth", "head", (0, 18, -6.2))
    r.cube("teeth", (-2.1, 0, -0.5), (2, 3, 1), "tooth")
    r.cube("teeth", (0.1, 0, -0.5), (2, 3, 1), "tooth")
    r.bone("jaw", "head", (0, 18, -0.5))
    r.cube("jaw", (-4.5, 0, -6), (9, 2, 6), "lip")
    # --- throat: a sac under the jaw, and its fired twin (shown only in the final firing)
    for nm, mat, inf in (("throat", "throat", 0.0), ("hot", "hot", 0.15)):
        r.bone(nm, "head", (0, 19.5, -3))
        r.cube(nm, (-3.5, -0.5, -3), (7, 3, 5), mat, inflate=inf)
    # --- forelimbs: short upper arm, small precise paw
    for side, sx in (("l", -1), ("r", 1)):
        arm = "arm_" + side
        r.seg(arm, "chest", (4 * sx, 19, -3), (4.5 * sx, 21.5, -5), 2, 2, "limb", xref=(1, 0, 0), extra=0.5)
        r.seg("fore_" + side, arm, (4.5 * sx, 21.5, -5), (4.5 * sx, 23, -7), 2, 2, "limb", xref=(1, 0, 0), extra=0.6)
        r.bone("paw_" + side, "fore_" + side, (4.5 * sx, 23, -7), world_rot=np.eye(3))   # flat on the ground
        r.cube("paw_" + side, (-1.5, 0, -2.5), (3, 1, 3), "paw")
        r.cube("paw_" + side, (-1.5, 0, -3.5), (3, 1, 1), "toe")
    # --- haunches folded flat against the flanks, big webbed hind feet
    for side, sx in (("l", -1), ("r", 1)):
        h = "haunch_" + side
        r.bone(h, "body", (5 * sx, 19.5, 4.5), rot=(0.35, 0, 0))
        r.cube(h, (-1.5 if sx < 0 else -1.5, -3, -4), (3, 5, 7), "hide")
        r.bone("foot_" + side, h, (5.5 * sx, 23, 1.5), world_rot=np.eye(3))        # flat on the ground
        r.cube("foot_" + side, (-2, 0, -4), (4, 1, 5), "paw")
        r.cube("foot_" + side, (-1.5, -1.5, -1), (3, 2, 3), "hide")       # ankle folded up under the haunch
        r.cube("foot_" + side, (-2.5, 0, -5.5), (5, 1, 2), "toe")
    # --- a short flat tail
    r.seg("tail", "body", (0, 20.5, 7.5), (0, 22.5, 12), 4, 2, "hide", xref=(1, 0, 0))
    r.seg("tail_tip", "tail", (0, 22.5, 12), (0, 23.3, 15), 3, 1, "hide", xref=(1, 0, 0))
    # --- the wet cups on the shelf, rims pinched lopsided
    for i, (x, w, hgt, d) in enumerate(CUPS):
        c = "cup%d" % i
        r.bone(c, "root", (x, 24, CUP_Z))
        r.cube(c, (-w / 2, -hgt, -d / 2), (w, hgt, d), "clay")
        r.bone(c + "_rim", c, (x, 24 - hgt, CUP_Z), rot=(0.12 * (1 - i), 0, 0.16 * (i - 1) or 0.14))
        r.cube(c + "_rim", (-w / 2 - 0.5, -1, -d / 2 - 0.5), (w + 1, 1, d + 1), "rim")
    r.m.pack()
    return r.m


# ------------------------------------------------------------------ paint
HIDE = K.ramp9("#260e06", "#4e1a0a", "#7e2c0e", "#aa4414", "#d0601c", "#e8863a", "#f6b470")
OCHRE = K.ramp9("#3c2810", "#6a4a1e", "#9c7430", "#c89c48", "#e2c06c", "#f2dc9c", "#fff4d0")
SMOKE = K.ramp9("#141210", "#2a2622", "#423c36", "#5e564c", "#7e7466", "#a29886", "#cac0ac")
HOT = K.ramp9("#2a0604", "#5c0e06", "#940e08", "#c81e0c", "#ee4a18", "#ff8a3a", "#ffd090")
CLAY = K.ramp9("#1c1816", "#342e2a", "#504640", "#6c605a", "#8a7e74", "#aa9e92", "#cec4b6")
EYE = K.ramp9("#060404", "#141010", "#2a2018", "#4a3a28", "#806440", "#d0a868", "#fff0c0")
TOOTH = K.ramp9("#4a3a20", "#7a6638", "#b09a60", "#dcc890", "#f2e6be", "#fffaea")


def hide(t, base=3.3):
    """Clay-orange skin, smoke-dark across the back, warty, ochre lower down the flanks."""
    P = t.P
    lv = base + 0.45 * t.up + 0.6 * K.pb.mottle(P, 31)
    if t.fi >= 2:
        if t.edge_top:
            lv += 0.8
        elif t.edge_bot:
            lv -= 0.9
    if K.hsh(int(P[0] * 2), int(P[1] * 2), int(P[2] * 2), 5) % 13 == 0:
        lv += 1.3                                                   # warts
    if t.fi == 1:
        return K.lv_col(3.4 + 0.3 * K.noise(P, 1.4, 4), OCHRE, 1)
    if t.up > 0.5 and K.noise(P, 1.6, 33) + 0.5 * K.noise(P, 4.0, 34) > 0.35:
        return K.lv_col(lv - 0.2, SMOKE, t.fi)                     # soot patches on the back
    if t.fi >= 2 and P[1] > 20.5:
        return K.lv_col(lv, OCHRE, t.fi)
    return K.lv_col(lv, HIDE, t.fi)


def texel(t):
    m, P = t.c.mat, t.P
    if m == "hide":
        return hide(t)
    if m == "skull":
        if t.fi == 3 and t.c.size[1] == 4 and t.y >= t.hh - 1:
            return K.lv_col(1.6, HIDE, None)                         # mouth line
        return hide(t, 3.5)
    if m == "snout":
        lv = 3.8 + 0.4 * t.up + 0.4 * K.noise(P, 1.5, 7)
        if t.fi == 3 and t.y == 0 and t.x in (1, t.w - 2):
            return K.lv_col(1.2, SMOKE, None)                        # nostrils
        return K.lv_col(lv, HIDE, t.fi)
    if m == "cheek":
        lv = 4.0 + 0.4 * t.up + 0.4 * K.noise(P, 1.3, 9)
        if t.fi in (2, 4) and (t.x + t.y) % 3 == 0:
            lv -= 0.6
        if t.edge_bot:
            return K.lv_col(3.8, OCHRE, t.fi)
        return K.lv_col(lv, HIDE, t.fi)
    if m == "eye":
        lv = 1.4 + 0.4 * t.up
        if t.fi == 0:
            lv = 3.4 if (t.x + t.y) % 2 else 3.0
            return K.lv_col(lv, HIDE, 0)                             # lidded top
        if t.fi == 3 and t.x == 0 and t.y == 0:
            lv = 6.6
        elif t.fi in (2, 4, 3) and t.y == 1:
            return K.lv_col(4.6, EYE, None)                          # amber band
        return K.lv_col(lv, EYE, None)
    if m == "tooth":
        lv = 4.2 + 0.5 * t.up - (1.4 if t.edge_bot and t.fi >= 2 else 0) + (0.8 if t.x == 0 else 0)
        return K.lv_col(lv, TOOTH, t.fi)
    if m == "lip":
        if t.fi == 0:
            return K.lv_col(2.0 + 0.4 * K.noise(P, 2, 3), HOT, None)  # inside of the mouth
        return hide(t, 3.6)
    if m == "throat":
        lv = 4.2 + 0.3 * K.noise(P, 1.2, 13)
        if t.fi in (1, 2, 3, 4) and int(P[2] + P[0] * 0.5) % 2 == 0:
            lv -= 0.6                                                # throat pleats
        return K.lv_col(lv, OCHRE, t.fi)
    if m == "hot":
        lv = 4.2 + 0.8 * K.noise(P, 1.4, 17)
        if t.fi in (1, 2, 3, 4) and int(P[2] + P[0] * 0.5) % 2 == 0:
            lv += 0.9
        return K.lv_col(lv, HOT, None)
    if m == "belly":
        return K.lv_col(4.0 + 0.4 * K.noise(P, 1.3, 19) - (0.6 if t.edge_side else 0), OCHRE, t.fi)
    if m == "limb":
        return K.member(t, HIDE, seed=21, base=3.7)
    if m == "paw":
        lv = 3.6 + 0.4 * t.up + 0.3 * K.noise(P, 1.5, 23)
        if t.fi == 0 and t.x % 2 == 1:
            lv -= 0.8                                                # finger grooves
        return K.lv_col(lv, OCHRE if t.fi == 1 else HIDE, t.fi)
    if m == "toe":
        lv = 3.2 + (1.0 if t.x % 2 == 0 else -0.4)
        return K.lv_col(lv, OCHRE, t.fi)
    if m == "clay":
        lv = 3.1 + 0.4 * t.up + 0.5 * K.noise(P, 1.8, 27)
        if t.fi >= 2 and t.y == 0:
            lv += 1.0                                                # wet shine under the rim
        if t.fi >= 2 and t.x == 0 and t.y < t.hh - 1:
            lv += 0.7
        if t.fi >= 2 and t.y == t.hh - 1:
            lv -= 0.9
        if t.fi >= 2 and K.hsh(int(P[0] * 3), int(P[1] * 3), int(P[2] * 3), 2) % 7 == 0:
            lv -= 0.8                                                # thumb dents
        return K.lv_col(lv, CLAY, t.fi)
    if m == "rim":
        if t.fi == 0 and 0 < t.x < t.w - 1 and 0 < t.y < t.hh - 1:
            return K.lv_col(1.0 + 0.3 * t.x / max(t.w, 1), CLAY, None)   # the hollow
        lv = 3.8 + 0.5 * t.up + (0.8 if t.fi == 0 and (t.x + t.y) % 3 == 0 else 0)
        return K.lv_col(lv, CLAY, t.fi)
    return (255, 0, 255)


def sheets(m):
    return [("kilnmouth", K.Paint(m, texel, ao_skip=("eye", "tooth")).base)]


# ------------------------------------------------------------------ clips
CUP_NAMES = ["cup0", "cup1", "cup2"]
# right forelimb (arm, fore, paw) poses that put the palm over / on the right-hand cup with the body leaned in;
# solved against the bone positions. The left limb mirrors them.
PAT_UP = ((-68, 0, -26), (14, 0, 0), (56, 0, 0))
PAT_DOWN = ((-54, 0, -30), (12, 0, 0), (60, 0, 0))


def clips():
    out = []
    # idle, 4 s: slow throat breathing, eyes looking about.
    z3 = (0, 0, 0)
    lean = (0, 0.3, -2.5)
    up, down = PAT_UP, PAT_DOWN
    c = Clip("idle", 4.0)
    c.wave("body", "pos", 1, 0.65, 1, 0)
    c.wave("head", "rot", 1, 4, 1, 40)
    c.wave("head", "rot", 0, 1.5, 2, 90)
    c.wave("throat", "scale", 1, 0.15, 2, 0)
    c.wave("throat", "scale", 0, 0.05, 2, 0)
    c.key("eye_l", "scale", [(0, (1, 1, 1)), (3.4, (1, 1, 1)), (3.5, (1, 0.3, 1)), (3.6, (1, 1, 1)), (4.0, (1, 1, 1))])
    c.key("eye_r", "scale", [(0, (1, 1, 1)), (3.4, (1, 1, 1)), (3.5, (1, 0.3, 1)), (3.6, (1, 1, 1)), (4.0, (1, 1, 1))])
    c.wave("tail", "rot", 1, 4, 1, 0)
    c.wave("arm_l", "rot", 0, 2.1, 1, 0)
    c.wave("arm_r", "rot", 0, 2.1, 1, 180)
    out.append(c)

    # pat, 1.6 s once (played now and then while it has cups): it leans in and pats the right-hand cup flat.
    pt = Clip("pat", 1.6, loop=False, blend=4)
    pt.key("body", "pos", [(0, z3), (0.3, lean), (1.2, lean), (1.6, z3)])
    pt.key("chest", "rot", [(0, z3), (0.3, (10, 0, 0)), (1.2, (10, 0, 0)), (1.6, z3)])
    pt.key("head", "rot", [(0, z3), (0.3, (-12, -6, 0)), (1.2, (-12, -6, 0)), (1.6, z3)])
    for j, bone in enumerate(("arm_r", "fore_r", "paw_r")):
        pt.key(bone, "rot", [(0, z3), (0.3, up[j]), (0.45, down[j]), (0.65, up[j]), (0.8, down[j]), (1.0, up[j]),
                             (1.6, z3)])
    out.append(pt)

    # walk, 1 s: a low waddle, diagonal pairs, the body rolling over each step.
    w = Clip("walk", 1.0)
    for side, sg in (("l", 1), ("r", -1)):
        ph = 0 if side == "l" else 180
        w.wave("arm_" + side, "rot", 0, 14, 1, ph)
        w.wave("fore_" + side, "rot", 0, -5, 1, ph + 60)
        w.wave("paw_" + side, "rot", 0, -5, 1, ph + 90)
        w.wave("haunch_" + side, "rot", 0, -13, 1, ph)
        w.wave("foot_" + side, "rot", 0, 6, 1, ph + 60)
    w.wave("body", "rot", 2, 2.5, 1, 90)
    w.wave("body", "rot", 1, 2, 1, 0)
    w.wave("body", "pos", 1, 0.6, 2, 0)
    w.wave("head", "rot", 1, -2, 1, 20)
    w.wave("tail", "rot", 1, 5, 1, 120)
    w.wave("tail_tip", "rot", 1, 7, 1, 60)
    out.append(w)

    # fire, 2 s: head up, jaw a crack open, the throat swelling and settling like bellows.
    f = Clip("fire", 2.0)
    _firing(f, 1.13, 0.09)
    out.append(f)

    # fire_final, 2 s: the same, deeper, the throat gone red hot.
    ff = Clip("fire_final", 2.0)
    _firing(ff, 1.3, 0.12, jaw=-16)
    ff.wave("body", "pos", 1, 0.5, 2, 0)
    out.append(ff)

    # turn, 1.8 s once: at dawn it leans in, the left paw turns the left cup, the nose nudges the middle one round,
    # the right paw turns the right cup. Each cup ends a quarter turn round.
    tn = Clip("turn", 1.8, loop=False, blend=4)
    up, down = PAT_UP, PAT_DOWN
    tn.key("body", "pos", [(0, z3), (0.25, lean), (1.5, lean), (1.8, z3)])
    tn.key("chest", "rot", [(0, z3), (0.25, (10, 0, 0)), (1.5, (10, 0, 0)), (1.8, z3)])
    tn.key("head", "rot", [(0, z3), (0.25, (-12, 14, 0)), (0.65, (-12, 0, 0)), (0.8, (12, 0, 0)), (0.95, (12, -20, 0)),
                           (1.1, (-12, -12, 0)), (1.5, (-12, -12, 0)), (1.8, z3)])
    mir = lambda v: (v[0], -v[1], -v[2])  # noqa: E731
    for side, t0, f in (("l", 0.2, mir), ("r", 1.0, lambda v: v)):
        for j, bone in enumerate(("arm_", "fore_", "paw_")):
            u, d = f(up[j]), f(down[j])
            twist = (d[0], d[1] + (25 if side == "l" else -25), d[2]) if bone == "paw_" else d
            tn.key(bone + side, "rot", [(0, z3), (t0, u), (t0 + 0.15, d), (t0 + 0.4, twist), (t0 + 0.5, u), (t0 + 0.7, z3),
                                        (1.8, z3)])
    for i, (cup, t0) in enumerate(zip(CUP_NAMES, (0.35, 0.8, 1.15))):
        tn.key(cup, "rot", [(0, z3), (t0, z3), (t0 + 0.25, (0, -90, 0)), (1.8, (0, -90, 0))])
    out.append(tn)
    return out


def _firing(c, swell, pulse, jaw=-9):
    L = c.length
    c.key("head", "rot", [(0, (-14, 0, 0)), (L, (-14, 0, 0))])
    c.key("chest", "rot", [(0, (-6, 0, 0)), (L, (-6, 0, 0))])
    c.key("jaw", "rot", [(0, (jaw, 0, 0)), (L, (jaw, 0, 0))])
    for part in ("throat", "hot"):
        c.key(part, "scale", [(0, (swell, swell, swell)), (L, (swell, swell, swell))])
        c.wave(part, "scale", 0, pulse, 2, 0)
        c.wave(part, "scale", 1, pulse * 1.3, 2, 0)
        c.key(part, "pos", [(0, (0, 0.8, 0)), (L, (0, 0.8, 0))])
    c.wave("cheek_l", "rot", 1, -4, 2, 0)
    c.wave("cheek_r", "rot", 1, 4, 2, 0)
    c.wave("arm_l", "rot", 0, 3, 2, 180)
    c.wave("arm_r", "rot", 0, 3, 2, 180)


# ------------------------------------------------------------------ renders
def vis(cups, hot=False):
    v = {"cup%d" % i: i < cups for i in range(3)}
    v["hot"] = hot
    v["throat"] = not hot
    return v


def renders(m, tex, clips_):
    cl = {c.name: c for c in clips_}
    T = tex["kilnmouth"]
    P = lambda n, t, v: K.pose_of(m, [(cl[n], t, 1)], v)  # noqa: E731
    out = []
    out.append(("Kilnmouth, three wet cups", K.shot([(m, T, P("idle", 0.5, vis(3)), (0, 0, 0))], yaw=-38, pitch=18, px=14,
                                                    size=(420, 345), ground=270)))
    out.append(("Front, counting cups", K.shot([(m, T, P("idle", 0.5, vis(3)), (0, 0, 0))], yaw=0, pitch=10, px=14,
                                               size=(420, 345), ground=270)))
    out.append(("Patting a cup", K.shot([(m, T, P("pat", 0.45, vis(3)), (0, 0, 0))], yaw=-70, pitch=12, px=14,
                                        size=(420, 345), ground=270)))
    out.append(("Firing, throat swelling", K.shot([(m, T, P("fire", 0.0, vis(0)), (0, 0, 0))], yaw=-60, pitch=10, px=14,
                                                  size=(420, 345), ground=270)))
    out.append(("Final firing, hot throat", K.shot([(m, T, P("fire_final", 0.0, vis(0, True)), (0, 0, 0))], yaw=-35, pitch=4,
                                                   px=14, size=(420, 345), ground=270)))
    out.append(("Dawn quarter-turn", K.shot([(m, T, P("turn", 0.5, vis(3)), (0, 0, 0))], yaw=-25, pitch=30, px=14,
                                            size=(420, 345), ground=270)))
    out.append(("Walking", K.shot([(m, T, P("walk", 0.25, vis(0)), (0, 0, 0))], yaw=-90, pitch=6, px=14,
                                  size=(420, 345), ground=270)))
    return out
