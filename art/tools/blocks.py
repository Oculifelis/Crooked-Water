"""Block textures, block models and item icons for Crooked Water (everything that is not a creature).

    python art/tools/blocks.py [--preview OUT_DIR]

Every texture starts from a vanilla 1.21.1 texture (read straight from the client jar) and is gradient-mapped onto the
mod's own ramps, so the grain is vanilla's and the colours are the creatures'. generate_assets.py no longer writes any
of these files; this script is their only source.
"""
import io
import json
import os
import sys
import zipfile

import numpy as np
from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
MOD = os.path.normpath(os.path.join(HERE, "..", ".."))
RES = os.path.join(MOD, "src", "main", "resources", "assets", "crooked_water")
CLIENT = os.path.expanduser("~/AppData/Roaming/PrismLauncher/libraries/com/mojang/minecraft/1.21.1/minecraft-1.21.1-client.jar")
NS = "crooked_water"

_jar = zipfile.ZipFile(CLIENT)


def vanilla(path):
    """RGBA float array of a vanilla texture, e.g. 'block/stripped_oak_log'."""
    im = Image.open(io.BytesIO(_jar.read(f"assets/minecraft/textures/{path}.png"))).convert("RGBA")
    return np.asarray(im, np.float32)[:16, :16].copy()


def hx(s):
    return np.array([int(s[i:i + 2], 16) for i in (1, 3, 5)], np.float32)


def ramp(*anchors, n=16):
    cols = [hx(a) for a in anchors]
    out = []
    for i in range(n):
        f = i / (n - 1) * (len(cols) - 1)
        k = min(int(f), len(cols) - 2)
        t = f - k
        out.append(cols[k] * (1 - t) + cols[k + 1] * t)
    return np.array(out)


def lum(a):
    return a[..., 0] * 0.299 + a[..., 1] * 0.587 + a[..., 2] * 0.114


def gmap(src, rmp, lo=0.0, hi=1.0, shift=None):
    """Gradient-map src's luminance (stretched to lo..hi) onto a ramp; alpha kept. shift: per-pixel value offsets."""
    L = lum(src)
    m = src[..., 3] > 0
    a, b = L[m].min(), L[m].max()
    t = (L - a) / max(b - a, 1e-6) * (hi - lo) + lo
    if shift is not None:
        t = t + shift
    idx = np.clip(np.round(t * (len(rmp) - 1)), 0, len(rmp) - 1).astype(int)
    out = np.zeros_like(src)
    out[..., :3] = rmp[idx]
    out[..., 3] = src[..., 3]
    return out


def save_png(arr, rel):
    path = os.path.join(RES, "textures", rel + ".png")
    os.makedirs(os.path.dirname(path), exist_ok=True)
    Image.fromarray(np.clip(np.round(arr), 0, 255).astype(np.uint8), "RGBA").save(path)
    return path


def save_json(obj, rel):
    path = os.path.join(RES, rel)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8", newline="\n") as f:
        json.dump(obj, f, indent=2)
        f.write("\n")


Y, X = np.mgrid[0:16, 0:16]

# ------------------------------------------------------------------ ramps (from the approved creatures)
OAK = ramp("#2e2016", "#4a3524", "#6a4c32", "#86643f", "#a17d52", "#b99467", "#cdac7c")  # weathered dock oak
BRASS = ramp("#26221a", "#4a4026", "#706238", "#948048", "#b09a5a", "#cab478", "#e4d6a4")  # cool shadow, warm light
OCHRE = ramp("#3c2612", "#6a421e", "#966432", "#ba884a", "#d4a866", "#eacb92")         # Kilnmouth ochre clay
MOUTH = ramp("#120c10", "#22161a", "#38221e", "#4e3024", "#643e2a")                     # dark fired throat
IVORY = ramp("#56585a", "#8a8a84", "#b4b0a2", "#d2cdbb", "#e8e3d0", "#f6f2e2")          # silk / tooth ivory
GLAZE = ramp("#9a9aa2", "#b4b2b4", "#cac6c2", "#dcd8d0", "#ece8e0", "#faf8f2")         # tinted by the dye
CLAY = ramp("#1c1816", "#3a3430", "#5e5650", "#847a70", "#a89e92", "#cec4b6")          # wet grey clay (soft cup)
PARCEL = ramp("#241a10", "#46321c", "#6c4e2c", "#94703e", "#b89458", "#d4b47c", "#ecd6a8")
TWINE = ramp("#2c2014", "#504028", "#7a643e", "#a48c5c", "#c8b282", "#e6d6ac")
SLATE = ramp("#0a1018", "#1c2a36", "#344a58", "#587080", "#90a8b4")


# ------------------------------------------------------------------ block textures
def dock_wood():
    side = gmap(vanilla("block/stripped_oak_log"), OAK, 0.18, 0.92)
    top = gmap(vanilla("block/stripped_oak_log_top"), OAK, 0.12, 0.95)
    return side, top


def dock_brass():
    """Brass sheet: rows 0-3 a deep band, rows 4-5 a thin band, rows 6-15 a plate. Each bevelled, lit from the top left."""
    grain = lum(vanilla("block/gold_block"))
    g = (grain - grain.mean()) / max(grain.std(), 1e-6) * 0.045
    t = np.zeros((16, 16), np.float32)
    # deep band
    t[0] = 0.92
    t[1:3] = 0.70
    t[3] = 0.34
    # thin band
    t[4] = 0.88
    t[5] = 0.42
    # plate: light top/left edge, dark bottom/right edge, soft vertical gradient inside
    t[6:16] = 0.62 - (Y[6:16] - 6) * 0.018
    t[6, :] = 0.90
    t[6:16, 0] = np.maximum(t[6:16, 0], 0.80)
    t[15, :] = 0.30
    t[6:16, 15] = 0.36
    t[6, 15] = 0.62
    t[15, 0] = 0.52
    # a rivet near each end of the plate
    for x in (3, 12):
        t[10, x] = 0.95
        t[11, x] = 0.40
    t[1:3, 0] += 0.10
    t[1:3, 15] -= 0.12
    t = t + g * (t > 0.4)
    idx = np.clip(np.round(t * (len(BRASS) - 1)), 0, len(BRASS) - 1).astype(int)
    out = np.zeros((16, 16, 4), np.float32)
    out[..., :3] = BRASS[idx]
    out[..., 3] = 255
    return out


def pot_glaze():
    """Near-white glaze the dye tints. A bright shoulder, soft fall-off and two runs of thicker glaze."""
    grain = lum(vanilla("block/terracotta"))
    g = (grain - grain.mean()) / max(grain.std(), 1e-6) * 0.08
    t = 0.86 - np.clip(Y - 6, 0, 9) * 0.035          # side faces: v6 is the shoulder, v15 the base
    t[6] = 1.0                                       # shoulder catch-light
    t[7] = 0.93
    # thicker runs of glaze, symmetric about the middle
    for x0 in (3, 12):
        for y in range(8, 13):
            t[y, x0] -= 0.10 if y < 12 else 0.18
        t[12, x0] -= 0.04
    # edge darkening so each face reads as rounded
    t[:, 0] -= 0.07
    t[:, 15] -= 0.10
    t = t + g
    idx = np.clip(np.round(t * (len(GLAZE) - 1)), 0, len(GLAZE) - 1).astype(int)
    out = np.zeros((16, 16, 4), np.float32)
    out[..., :3] = GLAZE[idx]
    out[..., 3] = 255
    return out


def pot_clay():
    """Unglazed ochre clay for the foot and the rim, with terracotta's grain."""
    shade = np.zeros((16, 16), np.float32)
    shade[0] = 0.22   # bevel light on the first row
    shade[15] = -0.25
    shade[:, 0] += 0.08
    shade[:, 15] -= 0.12
    out = gmap(vanilla("block/terracotta"), OCHRE, 0.40, 0.56, shift=shade)
    out[..., 3] = 255
    return out


def pot_mouth():
    """Dark throat: darkest just under the upper lip, a faint warm glow lower down, terracotta grain."""
    grain = lum(vanilla("block/terracotta"))
    g = (grain - grain.mean()) / max(grain.std(), 1e-6) * 0.07
    t = 0.18 + np.clip(Y - 6, 0, 9) * 0.06
    t[:7] = 0.15
    t = t + g
    idx = np.clip(np.round(t * (len(MOUTH) - 1)), 0, len(MOUTH) - 1).astype(int)
    out = np.zeros((16, 16, 4), np.float32)
    out[..., :3] = MOUTH[idx]
    out[..., 3] = 255
    return out


def pot_tooth():
    """Ivory tooth: the 2x2 at u0-2 v0-2 is a tooth front (lit top left), the rest is plain ivory for particles."""
    grain = lum(vanilla("block/white_wool"))
    g = (grain - grain.mean()) / max(grain.std(), 1e-6) * 0.05
    t = 0.70 - Y * 0.012 + g
    t[0, 0], t[0, 1], t[1, 0], t[1, 1] = 1.0, 0.82, 0.78, 0.52   # tooth front
    t[0, 2], t[1, 2] = 0.66, 0.44                                # tooth side (1 wide)
    idx = np.clip(np.round(t * (len(IVORY) - 1)), 0, len(IVORY) - 1).astype(int)
    out = np.zeros((16, 16, 4), np.float32)
    out[..., :3] = IVORY[idx]
    out[..., 3] = 255
    return out


# ------------------------------------------------------------------ item icons
IVORY_SPOOL = ramp("#3e3a3a", "#6e6a62", "#a29c8c", "#c8c2ae", "#e2dcc8", "#f6f2e2")   # silk with a warm-grey edge


def _pick(rmp, t):
    return rmp[int(np.clip(round(t * (len(rmp) - 1)), 0, len(rmp) - 1))]


def _grain(path, k):
    g = lum(vanilla(path))
    return (g - g.mean()) / max(g.std(), 1e-6) * k


def _soften(t, m, k, passes):
    """Low-opacity blend of a tone field with its masked 3x3 mean, for soft gradients without hard steps."""
    t = t.copy()
    for _ in range(passes):
        s = np.zeros_like(t)
        n = np.zeros_like(t)
        for dy in (-1, 0, 1):
            for dx in (-1, 0, 1):
                s += np.roll(np.roll(t * m, dy, 0), dx, 1)
                n += np.roll(np.roll(m.astype(float), dy, 0), dx, 1)
        avg = np.where(n > 0, s / np.maximum(n, 1), t)
        t = np.where(m, t * (1 - k) + avg * k, t)
    return t


def _rows(rows):
    m = np.zeros((16, 16), bool)
    for y, (l, r) in rows.items():
        m[y, l:r + 1] = True
    return m


def _edge2(out, m, rmp_of, lit, dark):
    """Two-tone outline on the mask edge: lit tone top and left, darkest bottom and right."""
    for y, x in zip(*np.nonzero(m)):
        def gone(dy, dx):
            a, b = y + dy, x + dx
            return not (0 <= a < 16 and 0 <= b < 16) or not m[a, b]
        if gone(1, 0) or gone(0, 1):
            out[y, x, :3] = _pick(rmp_of(x, y), dark)
        elif gone(-1, 0) or gone(0, -1):
            out[y, x, :3] = _pick(rmp_of(x, y), lit)


def silk_span():
    """Ivory silk wound on a spool with bevelled brass flanges and an oak core, the loose end trailing off."""
    out = np.zeros((16, 16, 4), np.float32)
    Yg, Xg = np.mgrid[0:16, 0:16].astype(float)

    def put(x, y, c):
        if 0 <= x < 16 and 0 <= y < 16:
            out[y, x, :3] = c
            out[y, x, 3] = 255

    def paint(m, t, rmp):
        for y, x in zip(*np.nonzero(m)):
            put(x, y, _pick(rmp, t[y, x]))

    body = _rows({y: (4, 11) for y in range(4, 12)})
    u = (Xg - 4) / 7
    cyl = np.where(u < 0.3, 1 - (0.3 - u) * 1.1, 1 - (u - 0.3) * 1.05)
    t = 0.18 + cyl * 0.66 - (Yg - 4) * 0.012 + _grain("block/white_wool", 0.018)
    t += np.where((Yg % 2) == 0, 0.09, -0.09)                       # winding bands
    t -= np.where(Yg == 4, 0.16, 0) + np.where(Yg == 5, 0.06, 0)    # shade cast by the top flange
    t -= np.where(Yg == 11, 0.06, 0)
    paint(body, _soften(t, body, 0.12, 1), IVORY_SPOOL)
    fl = _rows({2: (3, 12), 3: (3, 12), 12: (3, 12), 13: (3, 12)})
    uf = (Xg - 3) / 9
    cf = np.where(uf < 0.3, 1 - (0.3 - uf) * 1.0, 1 - (uf - 0.3) * 1.1)
    tb = np.select([Yg == 2, Yg == 3, Yg == 12, Yg == 13],
                   [0.52 + cf * 0.36, 0.30 + cf * 0.40, 0.36 + cf * 0.42, 0.10 + cf * 0.26], 0)
    paint(fl, _soften(tb, fl, 0.3, 1), BRASS)
    _edge2(out, body | fl, lambda x, y: BRASS if y in (2, 3, 12, 13) else IVORY_SPOOL, 0.55, 0.0)
    for y in range(4, 12):
        put(4, y, _pick(IVORY_SPOOL, 0.52 + (0.08 if y % 2 == 0 else -0.06)))   # lit edge keeps the bands
    put(3, 2, _pick(BRASS, 0.62)); put(3, 3, _pick(BRASS, 0.42))                 # lit bevel on the left ends
    put(3, 12, _pick(BRASS, 0.5)); put(3, 13, _pick(BRASS, 0.2))
    put(4, 2, _pick(BRASS, 1.0)); put(4, 12, _pick(BRASS, 0.9))                  # one glint per flange
    put(7, 2, _pick(OAK, 0.30)); put(8, 2, _pick(OAK, 0.16))                     # oak core hole
    put(5, 6, _pick(IVORY_SPOOL, 1.0)); put(5, 8, _pick(IVORY_SPOOL, 0.97))      # silk sheen
    for x, y, tt in ((12, 9, 0.70), (13, 10, 0.78), (13, 11, 0.64), (14, 12, 0.70), (14, 13, 0.56), (15, 14, 0.46)):
        put(x, y, _pick(IVORY_SPOOL, tt))                                        # the loose end
    return out


def soft_cup():
    """Vanilla flower pot icon in wet grey clay, rim pinched low on the left, a wet glint on the right shoulder."""
    pot = vanilla("item/flower_pot")
    out = gmap(pot, CLAY, 0.05, 0.92)
    # lopsided rim: drop the left end of the rim by one pixel
    a = out.copy()
    for x in (3, 4):
        col = a[:, x].copy()
        a[1:, x] = col[:-1]
        a[0, x] = 0
    # keep the outline shut where the rim dropped
    out = a
    out[3, 4, :3] = CLAY[3]
    # wet glint
    out[5, 11, :3] = CLAY[-1]
    out[6, 11, :3] = CLAY[12]
    return out


def waterlogged_parcel():
    """Wrapped parcel with a twine cross, the lower half soaked dark and cool, one drip under it."""
    grain = lum(vanilla("item/leather"))
    gm = grain[grain > 0]
    g = np.where(grain > 0, (grain - (gm.mean() if gm.size else 0)) / max(gm.std() if gm.size else 1, 1e-6) * 0.05, 0)
    out = np.zeros((16, 16, 4), np.float32)

    def put(x, y, col):
        out[y, x, :3] = col
        out[y, x, 3] = 255

    # box in a slight top-down view: top face rows 3-6, front face rows 6-13, x 2..13
    for y in range(3, 14):
        for x in range(2, 14):
            top = y < 6
            if top:
                # top face narrows: a parallelogram leaning right
                if x < 2 + (5 - y) or x > 13 - (y - 3) * 0:
                    pass
                t = 0.80 - (y - 3) * 0.03
            else:
                t = 0.62 - (y - 6) * 0.025
            wet = max(0.0, (y - 8) / 6.0)               # soaked from row 9 down
            t = t - wet * 0.30 + g[y, x]
            t -= 0.06 if x >= 12 else 0
            t += 0.05 if x <= 3 else 0
            col = PARCEL[int(np.clip(round(t * (len(PARCEL) - 1)), 0, len(PARCEL) - 1))]
            if wet > 0:                                  # cool slate tinge where it is soaked
                s = SLATE[int(np.clip(round(t * (len(SLATE) - 1)), 0, len(SLATE) - 1))]
                col = col * (1 - 0.45 * wet) + s * (0.45 * wet)
            put(x, y, col)
    # carve the top face to a slanted lid: trim the far corners
    for x, y in ((2, 3), (3, 3), (13, 3), (2, 4)):
        out[y, x, 3] = 0
    # lid edge (where top meets front) catches light
    for x in range(3, 13):
        put(x, 6, PARCEL[5])
    put(2, 6, PARCEL[4])
    put(13, 6, PARCEL[3])
    # outline, two-tone: lit side lighter, shadow side darkest
    alpha = out[..., 3] > 0
    edge = np.zeros_like(alpha)
    for y in range(16):
        for x in range(16):
            if alpha[y, x]:
                n = [(y + dy, x + dx) for dy, dx in ((1, 0), (-1, 0), (0, 1), (0, -1))]
                if any(not (0 <= a < 16 and 0 <= b < 16) or not alpha[a, b] for a, b in n):
                    edge[y, x] = True
    for y, x in zip(*np.nonzero(edge)):
        shadow = x >= 12 or y >= 12
        col = SLATE[1] if shadow and y >= 9 else PARCEL[0] if shadow else PARCEL[2]
        put(x, y, col)
    # twine: one band round the front (column 7-8) and one across (row 9), knot on top
    for y in range(4, 14):
        c = TWINE[4] if y < 9 else TWINE[3] if y < 11 else TWINE[2]
        put(7, y, c)
        put(8, y, TWINE[2] if y < 9 else TWINE[1])
    for x in range(2, 14):
        c = TWINE[4] if x < 7 else TWINE[3]
        if x >= 12:
            c = TWINE[1]
        put(x, 9, c)
        put(x, 10, TWINE[1] if x not in (7, 8) else TWINE[2])
    put(7, 4, TWINE[5])
    put(7, 9, TWINE[5])
    put(8, 9, TWINE[3])
    # bow loops on the lid
    for x, y, c in ((6, 3, TWINE[4]), (9, 3, TWINE[3]), (5, 2, TWINE[3]), (10, 2, TWINE[2]), (6, 2, TWINE[5]), (9, 2, TWINE[4])):
        put(x, y, c)
    # water drip under the soaked corner
    put(4, 14, SLATE[3])
    put(4, 15, SLATE[4])
    out[15, 4, 3] = 200
    return out


# ------------------------------------------------------------------ block models
def face(tex, uv=None, tint=False, cull=None):
    f = {"texture": "#" + tex}
    if uv is not None:
        f["uv"] = uv
    if tint:
        f["tintindex"] = 0
    if cull:
        f["cullface"] = cull
    return f


def box(fr, to, faces, rotation=None, name=None):
    e = {"from": fr, "to": to, "faces": faces}
    if rotation:
        e["rotation"] = rotation
    if name:
        e["name"] = name
    return e


def all_faces(tex, tint=False, uv=None, skip=()):
    return {d: face(tex, uv(d) if callable(uv) else uv, tint) for d in ("down", "up", "north", "south", "west", "east") if d not in skip}


DISPLAY = {"gui": {"rotation": [30, 225, 0], "translation": [0, 0, 0], "scale": [0.625, 0.625, 0.625]},
           "ground": {"rotation": [0, 0, 0], "translation": [0, 3, 0], "scale": [0.25, 0.25, 0.25]},
           "fixed": {"rotation": [0, 0, 0], "translation": [0, 0, 0], "scale": [0.5, 0.5, 0.5]},
           "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 2.5, 0], "scale": [0.375, 0.375, 0.375]},
           "firstperson_righthand": {"rotation": [0, 45, 0], "translation": [0, 0, 0], "scale": [0.4, 0.4, 0.4]},
           "firstperson_lefthand": {"rotation": [0, 225, 0], "translation": [0, 0, 0], "scale": [0.4, 0.4, 0.4]}}


def gulp_pot():
    T = {"glaze": f"{NS}:block/pot_glaze", "clay": f"{NS}:block/pot_clay", "mouth": f"{NS}:block/pot_mouth",
         "tooth": f"{NS}:block/pot_tooth", "particle": f"{NS}:block/pot_clay"}
    G = dict(tint=True)
    el = []
    # foot ring (unglazed ochre)
    el.append(box([4, 0, 4], [12, 1, 12], all_faces("clay")))
    # base, narrower than the belly
    base = all_faces("glaze", **G, skip=("down",))
    base["down"] = face("clay")
    el.append(box([3, 1, 3], [13, 3, 13], base, name="base"))
    # mouth floor lip, standing out in front of the base
    floor = all_faces("glaze", **G, skip=("down",))
    floor["up"] = face("mouth", [4, 13, 12, 14])
    el.append(box([4, 2, 2], [12, 3, 3], floor, name="floor_lip"))
    # belly: widest part; its front face is the dark back wall of the mouth
    body = all_faces("glaze", **G, skip=("north", "down"))
    body["north"] = face("mouth", [4, 7, 12, 13])
    el.append(box([2, 3, 4], [14, 9, 14], body, name="belly"))
    for x0, inner in ((2, "east"), (12, "west")):
        cheek = all_faces("glaze", **G, skip=("down",))
        cheek[inner] = face("mouth", [2, 7, 4, 13])
        el.append(box([x0, 3, 2], [x0 + 2, 9, 4], cheek, name="cheek"))
    # shoulder, stepped in; its underside is the dark roof of the mouth
    sh = all_faces("glaze", **G)
    sh["down"] = face("mouth", [3, 0, 13, 10])
    el.append(box([3, 9, 3], [13, 11, 13], sh, name="shoulder"))
    # two small ceramic teeth hanging from the roof of the mouth, mirrored
    for x0 in (4.5, 10.5):
        tooth = {"north": face("tooth", [0, 0, 1, 2]), "south": face("tooth", [0, 0, 1, 2]),
                 "west": face("tooth", [1, 0, 2, 2]), "east": face("tooth", [2, 0, 3, 2]),
                 "down": face("tooth", [1, 1, 2, 2])}
        el.append(box([x0, 7, 3], [x0 + 1, 9, 4], tooth, name="tooth"))
    # neck hole and lopsided rim (unglazed ochre)
    el.append(box([6, 11, 6], [10, 11.25, 10], {"up": face("mouth", [6, 6, 10, 10])}, name="hole"))
    rim = lambda: all_faces("clay", skip=("down",))
    el.append(box([5, 11, 5], [6, 12, 11], rim(), name="rim_west"))           # the low side
    el.append(box([6, 11, 5], [10, 12.5, 6], rim(), name="rim_north"))
    el.append(box([6, 11, 10], [10, 12.5, 11], rim(), name="rim_south"))
    el.append(box([10, 11, 5], [11, 13.5, 11], rim(), name="rim_east",        # the high side, leaning out
                  rotation={"angle": -22.5, "axis": "z", "origin": [10.5, 11, 8]}))
    return {"parent": "minecraft:block/block", "textures": T, "elements": el, "display": DISPLAY}


def band(fr, to, rows):
    """Brass band around a post: sides use the band strip (rows), top/bottom the plate."""
    w = to[0] - fr[0]
    side = lambda: face("brass", [8 - w / 2, rows[0], 8 + w / 2, rows[1]])
    return box(fr, to, {"north": side(), "south": side(), "west": side(), "east": side(),
                        "up": face("brass", [fr[0], 6 + (16 - 6 - (to[2] - fr[2])) / 2, to[0], 6 + (16 - 6 - (to[2] - fr[2])) / 2 + (to[2] - fr[2])]),
                        "down": face("brass", [fr[0], 7, to[0], 7 + (to[2] - fr[2]) * 0.5])})


def post_body(fr, to):
    f = all_faces("wood", skip=("up", "down"))
    f["up"] = face("top", [fr[0], fr[2], to[0], to[2]])
    f["down"] = face("top", [fr[0], fr[2], to[0], to[2]])
    return box(fr, to, f, name="post")


def slip_post():
    T = {"wood": f"{NS}:block/dock_wood", "top": f"{NS}:block/dock_wood_top", "brass": f"{NS}:block/dock_brass",
         "particle": f"{NS}:block/dock_wood"}
    el = [post_body([5, 0, 5], [11, 15, 11]),
          band([4, 0, 4], [12, 2, 12], (0, 2)),
          band([4.5, 13, 4.5], [11.5, 15, 11.5], (4, 6)),
          box([6, 15, 6], [10, 16, 10], {"up": face("top", [6, 6, 10, 10]), "north": face("wood", [6, 0, 10, 1]),
                                         "south": face("wood", [6, 0, 10, 1]), "west": face("wood", [6, 0, 10, 1]),
                                         "east": face("wood", [6, 0, 10, 1])}, name="cap")]
    # mooring cleat: a brass bar across the post with two raised horns (mirrored)
    bar = {d: face("brass", [2, 7, 14, 8]) for d in ("north", "south")}
    bar.update({"up": face("brass", [2, 8, 14, 10]), "down": face("brass", [2, 12, 14, 14]),
                "west": face("brass", [6, 7, 8, 8]), "east": face("brass", [8, 7, 10, 8])})
    el.append(box([2, 9, 7], [14, 10, 9], bar, name="cleat"))
    for x0 in (2, 13):
        horn = {d: face("brass", [x0, 6, x0 + 1, 7]) for d in ("north", "south")}
        horn.update({"up": face("brass", [x0, 6, x0 + 1, 8]), "west": face("brass", [7, 6, 9, 7]), "east": face("brass", [7, 6, 9, 7])})
        el.append(box([x0, 10, 7], [x0 + 1, 11, 9], horn, name="horn"))
    return {"parent": "minecraft:block/block", "textures": T, "elements": el, "display": DISPLAY}


def wake_vane():
    T = {"wood": f"{NS}:block/dock_wood", "top": f"{NS}:block/dock_wood_top", "brass": f"{NS}:block/dock_brass",
         "particle": f"{NS}:block/dock_wood"}
    el = [post_body([6, 0, 6], [10, 11, 10]),
          band([5, 0, 5], [11, 2, 11], (0, 2)),
          band([5.5, 9, 5.5], [10.5, 11, 10.5], (4, 6)),
          box([7.5, 11, 7.5], [8.5, 13, 8.5], all_faces("brass", uv=[7, 8, 8, 10]), name="spindle")]
    # arrow shaft along z, head toward north (the way it points), fin at the tail (south)
    shaft = {"north": face("brass", [7, 4, 8, 5]), "south": face("brass", [7, 4, 8, 5]),
             "west": face("brass", [3, 4, 13, 5]), "east": face("brass", [3, 4, 13, 5]),
             "up": face("brass", [7, 3, 8, 13]), "down": face("brass", [7, 9, 8, 15])}
    el.append(box([7.5, 13, 4], [8.5, 14, 13], shaft, name="shaft"))
    head = {"north": face("brass", [6, 7, 9, 8]), "south": face("brass", [6, 7, 9, 8]),
            "west": face("brass", [6, 7, 9, 8]), "east": face("brass", [6, 7, 9, 8]),
            "up": face("brass", [6, 7, 9, 10]), "down": face("brass", [6, 12, 9, 15])}
    el.append(box([6.5, 13, 2], [9.5, 14, 5], head, rotation={"angle": 45, "axis": "y", "origin": [8, 13.5, 3.5]}, name="head"))
    fin = {"west": face("brass", [6, 6, 10, 9]), "east": face("brass", [10, 6, 6, 9]),
           "north": face("brass", [7, 6, 8, 9]), "south": face("brass", [7, 6, 8, 9]),
           "up": face("brass", [7, 6, 8, 10]), "down": face("brass", [7, 12, 8, 15])}
    el.append(box([7.5, 12, 11], [8.5, 15.5, 15], fin, name="fin"))
    return {"parent": "minecraft:block/block", "textures": T, "elements": el, "display": DISPLAY}


def write_all():
    side, top = dock_wood()
    save_png(side, "block/dock_wood")
    save_png(top, "block/dock_wood_top")
    save_png(dock_brass(), "block/dock_brass")
    save_png(pot_glaze(), "block/pot_glaze")
    save_png(pot_clay(), "block/pot_clay")
    save_png(pot_mouth(), "block/pot_mouth")
    save_png(pot_tooth(), "block/pot_tooth")
    save_png(silk_span(), "item/silk_span")
    save_png(soft_cup(), "item/soft_cup")
    save_png(waterlogged_parcel(), "item/waterlogged_parcel")
    save_json(gulp_pot(), "models/block/gulp_pot.json")
    save_json(slip_post(), "models/block/slip_post.json")
    save_json(wake_vane(), "models/block/wake_vane.json")


def preview(out_dir):
    sys.path.insert(0, "../_toolkit/blockiso")
    from modeliso import Assets, Structure, render
    os.makedirs(out_dir, exist_ok=True)
    a = Assets([CLIENT, os.path.join(MOD, "src", "main", "resources")])
    tiles = []
    for tint in ((0xce, 0x78, 0x4d), (0x3c, 0x44, 0xaa), (0x5e, 0x7c, 0x16)):
        a.tints["gulp_pot"] = tint
        a._tex.clear()
        for q in (0, 2):
            s = Structure(a)
            s.set((0, 0, 0), f"{NS}:gulp_pot", facing="north" if q == 2 else "south")
            tiles.append(render(s, S=16, quarter=q))
    for blk in ("slip_post", "wake_vane"):
        for q in (0, 2):
            s = Structure(a)
            s.set((0, 0, 0), f"{NS}:{blk}", facing="north")
            tiles.append(render(s, S=16, quarter=q))
    s = Structure(a)
    s.set((0, 0, 0), "minecraft:decorated_pot", facing="south")
    s.set((2, 0, 0), "minecraft:flower_pot")
    s.set((4, 0, 0), "minecraft:oak_fence")
    tiles.append(render(s, S=16, quarter=0))
    w = sum(t.width for t in tiles) + 8 * len(tiles)
    h = max(t.height for t in tiles)
    sheet = Image.new("RGBA", (w, h), (34, 36, 40, 255))
    x = 0
    for t in tiles:
        sheet.alpha_composite(t, (x, h - t.height))
        x += t.width + 8
    sheet = sheet.resize((sheet.width * 3, sheet.height * 3), Image.NEAREST)
    sheet.save(os.path.join(out_dir, "blocks_iso.png"))
    # flat textures beside kin, 1x and 6x, plus 3x3 tiles
    names = ["block/dock_wood", "block/dock_wood_top", "block/dock_brass", "block/pot_glaze", "block/pot_clay",
             "block/pot_mouth", "block/pot_tooth", "item/silk_span", "item/soft_cup", "item/waterlogged_parcel"]
    kin = ["block/stripped_oak_log", "block/stripped_oak_log_top", "block/gold_block", "block/terracotta", "block/terracotta",
           "block/terracotta", "block/white_wool", "item/lead", "item/flower_pot", "item/bundle"]
    cell = 16 * 6 + 8
    sheet = Image.new("RGBA", (cell * len(names), cell * 2 + 60 + 16 * 3 * 3), (34, 36, 40, 255))
    for i, (n, k) in enumerate(zip(names, kin)):
        im = Image.open(os.path.join(RES, "textures", n + ".png")).convert("RGBA")
        kn = Image.fromarray(vanilla(k).astype(np.uint8), "RGBA")
        sheet.alpha_composite(im.resize((96, 96), Image.NEAREST), (i * cell, 0))
        sheet.alpha_composite(kn.resize((96, 96), Image.NEAREST), (i * cell, cell))
        sheet.alpha_composite(im, (i * cell, cell * 2 + 8))
        sheet.alpha_composite(kn, (i * cell + 24, cell * 2 + 8))
        if n.startswith("block"):
            t3 = Image.new("RGBA", (48, 48))
            for yy in range(3):
                for xx in range(3):
                    t3.alpha_composite(im, (xx * 16, yy * 16))
            sheet.alpha_composite(t3.resize((96, 96), Image.NEAREST), (i * cell, cell * 2 + 40))
    sheet.save(os.path.join(out_dir, "textures_kin.png"))


if __name__ == "__main__":
    write_all()
    if "--preview" in sys.argv:
        preview(sys.argv[sys.argv.index("--preview") + 1])
    print("written")
