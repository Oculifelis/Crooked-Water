"""Punt: a river crab that wears an upturned punt as its shell, rolls it upright and ferries a rider.

States (RiverMob pose stage): 0 carry (hull upside down on its back), 1 boarding (hull rolls upright), 2 ferry.
A crab with no hull (shell < 0) hides under a lily pad. Hull sheets: punt_<wood>.png, one per boat wood.
"""
import math

import numpy as np

import cwkit as K
from cwkit import Clip, Rig, LIN

NAME, CLS = "punt", "PuntRig"
TEX_W, TEX_H = 128, 192

WOODS = {
    "oak": ("#91643d", "#ba935c"), "spruce": ("#60432d", "#805735"), "birch": ("#a78d56", "#d5bc85"),
    "jungle": ("#946c54", "#b88467"), "acacia": ("#a55736", "#ce7548"), "cherry": ("#a87373", "#e6aeab"),
    "dark_oak": ("#3f2c1f", "#67482e"), "mangrove": ("#69312a", "#99503d"), "bamboo": ("#a49342", "#cdb960"),
}

HULL_Y = 10.5      # hull pivot (world, carry); the seat top lands at y 11 when upright and lowered 3
FERRY_DROP = 3.0   # hull drop in ferry
BODY_SINK = 6.0    # crab body drop under the upright hull


# ------------------------------------------------------------------ geometry
def build():
    r = Rig(NAME, TEX_W, TEX_H)
    r.bone("root", None, (0, 24, 0))
    # --- the crab
    r.bone("body", "root", (0, 16, 0))
    r.cube("body", (-6, -3.5, -6), (12, 5, 11), "shell")          # carapace y 12.5..17.5
    r.cube("body", (-5, -2.5, -7), (10, 3, 1), "shell")           # brow plate
    r.cube("body", (-4.5, 1.5, -5), (9, 1, 9), "belly")           # sternum
    r.bone("head", "body", (0, 16, -6.5))
    r.cube("head", (-2.5, 0, -1.5), (5, 2, 1), "mouth")
    r.cube("head", (-1.5, 2, -1.2), (3, 1, 1), "mouth")
    r.seg("abdomen", "body", (0, 13.5, 3.5), (0, 9, 6.5), 7, 5, "soft")
    r.seg("abdomen_tip", "abdomen", (0, 9, 6.5), (0, 8.5, 2.5), 5, 4, "soft")
    # crooked eye stalks: out under the bow rim, then up in front of it
    for side, a, b, c in (("l", (-2, 15.5, -6.5), (-3.5, 16, -13), (-6, 9, -15.5)),
                          ("r", (2, 15, -6.5), (3.5, 15.5, -13.5), (6.5, 7, -15))):
        r.seg("eye_%s1" % side, "body", a, b, 1, 1, "stalk")
        r.seg("eye_%s2" % side, "eye_%s1" % side, b, c, 1, 1, "stalk")
        L = int(round(np.linalg.norm(np.subtract(c, b))))
        r.cube("eye_%s2" % side, (-1, L - 1, -1), (2, 2, 2), "eye")
    # claws: big one on the crab's right (-x), small on the left; both grip the hull rim near the bow
    for nm, sx, arm_a, arm_b, hand_b, aw, hw, hd in (
            ("claw_big", -1, (-4.5, 16.5, -5.5), (-8, 17.5, -9), (-9, 13.5, -11.5), 3, 4, 5),
            ("claw_small", 1, (4.5, 16.5, -5.5), (7, 17, -8.5), (8, 14, -11), 2, 3, 3)):
        r.seg(nm + "_arm", "body", arm_a, arm_b, aw, aw, "shell")
        L = int(round(np.linalg.norm(np.subtract(hand_b, arm_b))))
        r.seg(nm, nm + "_arm", arm_b, hand_b, hw, hd, "claw", xref=(sx, 0, 0))
        r.cube(nm, (-hw / 2 + 0.5, L, 0), (hw - 1, 3 if nm == "claw_big" else 2, hd // 2), "claw")       # fixed finger
        r.bone(nm + "_finger", nm, (0, L, 0), local=True)
        r.cube(nm + "_finger", (-hw / 2 + 0.5, 0, -hd / 2), (hw - 1, 3 if nm == "claw_big" else 2, hd // 2), "claw")
    # walking legs: hip at the body side, knee arched above it, foot on the ground
    for side, sx in (("l", -1), ("r", 1)):
        for i, (hz, kz, fz) in enumerate(((-3, -5, -7), (0, 0, 0.5), (3, 4.5, 6.5)), 1):
            hip, knee, foot = (6 * sx, 16.8, hz), (10.5 * sx, 15.4, kz), (14 * sx, 24, fz)
            up = "leg_%s%d" % (side, i)
            r.seg(up, "body", hip, knee, 2, 2, "leg", xref=(0, 0, 1))
            lo = up + "_lower"
            r.seg(lo, up, knee, foot, 2, 2, "leg", xref=(0, 0, 1), extra=-1)
            L = int(round(np.linalg.norm(np.subtract(foot, knee))))
            r.cube(lo, (-0.5, L - 1, -0.5), (1, 2, 1), "tip")
    r.bone("lily", "body", (0, 8.6, 1.5))
    r.cube("lily", (-7, 0, -7), (14, 0, 14), "pad")
    r.cube("lily", (1.5, -2, -3.5), (2, 2, 2), "flower")
    # --- the hull, built upright in its own frame, carried upside down (rest roll 180)
    r.bone("hull", "root", (0, HULL_Y, 1), rot=(0, 0, math.pi))
    r.cube("hull", (-6, 3.5, -10), (12, 1, 20), "plank")           # bottom boards
    r.cube("hull", (-1, 4.5, -9), (2, 1, 18), "keel")              # keel runner
    for side, sx in (("side_l", -1), ("side_r", 1)):
        r.bone(side, "hull", (6 * sx, 4.5, 0), rot=(0, 0, 0.23 * sx), local=True)
        x0 = -1 if sx < 0 else 0
        r.cube(side, (x0, -4, -11), (1, 4, 22), "plank")
        r.cube(side, (x0, -8, -13), (1, 4, 26), "plank")
        r.cube(side, (x0 - 0.5, -9, -14), (2, 1, 28), "rail")
    r.bone("bow", "hull", (0, 4, -10), rot=(0.44, 0, 0), local=True)
    r.cube("bow", (-7, -9, -1), (14, 9, 1), "board")
    r.cube("bow", (-7.5, -10, -1.5), (15, 1, 2), "rail")
    r.cube("bow", (-1, -7.5, -2), (2, 2, 1), "iron")
    r.bone("stern", "hull", (0, 4, 10), rot=(-0.44, 0, 0), local=True)
    r.cube("stern", (-7, -9, 0), (14, 9, 1), "board")
    r.cube("stern", (-7.5, -10, -0.5), (15, 1, 2), "rail")
    r.bone("seat", "hull", (0, -2.5, 1), local=True)
    r.cube("seat", (-7, 0, -2), (14, 1, 4), "rail")
    r.cube("seat", (-1, 1, -1), (2, 5, 2), "keel")
    r.m.pack()
    return r.m


# ------------------------------------------------------------------ paint
CRAB = K.ramp9("#1e0f1a", "#46172a", "#7a2730", "#ab4638", "#d06c4c", "#e99a74", "#f6cfa0")
SOFT = K.ramp9("#2e1c26", "#5c3640", "#91625f", "#c39385", "#e2bca6", "#f3dcc4", "#fff3e2")
BELLY = K.ramp9("#3a2026", "#6c3c3c", "#a46a5c", "#d29e86", "#ecc8aa", "#fae6cc")
EYE = K.ramp9("#07060c", "#14121c", "#2a2534", "#4c4458", "#8c8296", "#e8e2f2")
LILY = K.ramp9("#0c1e14", "#18341c", "#285024", "#3e6e2c", "#5a8c36", "#86ac48", "#bcd47a")
FLOWER = K.ramp9("#5c3c4c", "#8e6878", "#c09aa8", "#e6cad2", "#fff2f4")
IRON = K.ramp9("#14141a", "#2c2c34", "#4a4850", "#706c72", "#a29c9c", "#d4cec6")
MOSS = K.ramp9("#0e1a12", "#1c3020", "#2e4a28", "#46642e", "#62803c")


def wood_ramp(wood):
    d, l = (np.array(K.hx(c), float) for c in WOODS[wood])
    shadow = d * 0.38 + np.array([22, 14, 30]) * 0.62 * 0.55
    deep = d * 0.68 + np.array([20, 12, 24]) * 0.32
    hi = l * 0.72 + np.array([250, 236, 200]) * 0.28
    tohex = lambda v: "#%02x%02x%02x" % tuple(int(np.clip(x, 0, 255)) for x in v)  # noqa: E731
    return K.ramp9(tohex(shadow), tohex(deep), tohex(d), tohex(l), tohex(hi))


def eff_fi(t):
    """Face light by where the face points in the carried pose, not by its box face."""
    if t.up > 0.7:
        return 0
    if t.up < -0.7:
        return 1
    return t.fi if t.fi >= 2 else 3


def painter(wood):
    W = wood_ramp(wood)
    bamboo = wood == "bamboo"

    def plank(t, R, seed, board_w=4):
        c, P = t.c, t.P
        ax = K.axis_long(c)
        Q = list(P)
        Q[ax] *= 0.16
        lv = 3.25 + 0.35 * t.up
        lv += 0.75 * K.noise(Q, 1.1, seed) + 0.35 * K.noise(P, 2.5, seed + 3)
        # boards across the wide faces
        dims = [i for i in range(3) if i != ax and c.size[i] >= 6]
        for i in dims:
            q = P[i] - c.origin[i]
            if bamboo:
                if int(q) % 2 == 1:
                    lv -= 0.5
            elif abs(q % board_w) < 0.55 and 0.6 < q < c.size[i] - 0.6:
                lv -= 1.6
        along = P[ax] - c.origin[ax]
        if bamboo and int(along) % 6 == 0:
            lv += 0.9
        # nails at the ribs
        if not bamboo and int(along) % 6 == 3 and (t.edge_top or t.edge_bot) and t.fi >= 2:
            return K.lv_col(lv - 1.4, IRON, eff_fi(t))
        if t.edge_top:
            lv += 0.6
        elif t.edge_bot:
            lv -= 0.6
        # tarred rim band (the waterline when afloat)
        if c.mat == "plank" and t.fi >= 2 and c.size[1] == 4 and c.origin[1] == -4 and t.y >= t.hh - 2:
            lv -= 1.0
        # wet line and moss low on the outer hull (the top when carried)
        if c.mat == "plank" and t.up > 0.7 and K.noise(P, 2.0, seed + 9) + 0.5 * K.noise(P, 0.9, seed + 2) > 0.45:
            return K.lv_col(lv - 0.2, MOSS, 0)
        return K.lv_col(lv, R, eff_fi(t))

    def texel(t):
        m = t.c.mat
        P = t.P
        if m in ("plank", "board"):
            return plank(t, W, 11 if m == "plank" else 17)
        if m == "rail":
            return plank(t, W, 23, board_w=99)
        if m == "keel":
            lv = 2.3 + 0.4 * t.up + 0.5 * K.noise(P, 1.5, 5)
            return K.lv_col(lv, W, eff_fi(t))
        if m == "iron":
            return K.lv_col(3.0 + 0.6 * t.up + (0.8 if t.edge_top else 0), IRON, eff_fi(t))
        if m == "shell":
            return shell(t)
        if m == "claw":
            return claw(t)
        if m == "leg":
            return leg(t)
        if m == "tip":
            return K.lv_col(1.6 + 0.6 * t.up, CRAB, t.fi)
        if m == "soft":
            return soft(t)
        if m == "belly":
            return K.lv_col(3.0 + 0.4 * K.noise(P, 1.5, 4) + (0.7 if t.edge_side else 0), BELLY, t.fi)
        if m == "mouth":
            lv = 2.4 + (0.9 if (t.x % 2 == 0) else 0) + 0.5 * t.up
            return K.lv_col(lv, BELLY, t.fi)
        if m == "stalk":
            return K.lv_col(3.2 + 0.4 * t.up + (0.6 if t.edge_side else 0), SOFT, t.fi)
        if m == "eye":
            lv = 1.6 + 0.5 * t.up
            if t.fi == 3 and t.x == 0 and t.y == 0:
                lv = 7.0
            elif t.fi in (2, 4) and t.y == 0:
                lv += 1.2
            return K.lv_col(lv, EYE, None)
        if m == "pad":
            return lily(t)
        if m == "flower":
            return K.lv_col(4.0 + 0.8 * t.up - (1.2 if t.edge_bot else 0), FLOWER, t.fi)
        return (255, 0, 255)

    return texel


def shell(t):
    c, P = t.c, t.P
    if t.fi == 0:
        lv = 3.6 + 0.9 * K.noise(P, 3.0, 41) + 0.3 * K.noise(P, 1.2, 42)
        ox, _, oz = c.origin
        cx = ox + c.size[0] / 2
        lv -= 0.8 * ((P[0] - cx) / (c.size[0] / 2)) ** 2
        cr = K.pb.crevice(P, 47)
        lv += -1.5 if cr < 0 else (0.6 if cr > 0 else 0)
        if K.hsh(int(P[0] * 2), int(P[2] * 2), 3) % 11 == 0:
            lv += 1.4   # pale tubercles
        return K.lv_col(lv, CRAB, 0)
    if t.fi == 1:
        return K.lv_col(3.2 + 0.3 * K.noise(P, 1.5, 4), BELLY, 1)
    lv = 3.4 + 0.6 * K.pb.mottle(P, 43)
    if t.edge_top:
        lv += 1.0
    elif t.edge_bot:
        lv -= 0.9
    if t.y == t.hh - 2 and t.hh >= 4:
        lv -= 0.8       # rim groove above the belly
    return K.lv_col(lv, CRAB, t.fi)


def claw(t):
    c, P = t.c, t.P
    span = max(c.size[1], 1)
    f = (P[1] - c.origin[1]) / span
    lv = 3.8 + 0.5 * t.up + 0.5 * K.pb.mottle(P, 51)
    if c.size[1] <= 3:   # fingers: dark tips
        lv -= 2.2 * f
    if K.hsh(int(P[0] * 3), int(P[1] * 3), int(P[2] * 3), 7) % 9 == 0:
        lv += 1.3
    if t.edge_top and t.fi >= 2:
        lv += 0.7
    return K.lv_col(lv, CRAB, t.fi)


def leg(t):
    c, P = t.c, t.P
    q = P[1] - c.origin[1]
    L = c.size[1]
    lv = 2.5 + 0.5 * t.up + 0.4 * K.noise(P, 1.6, 61)
    if q < 1.0:
        lv += 1.4      # pale joint
    elif q > L - 1.5:
        lv -= 0.8
    elif q < 2.0:
        lv -= 0.6
    if t.fi in (2, 4) and t.x == 0:
        lv += 0.5
    return K.lv_col(lv, CRAB, t.fi)


def soft(t):
    P = t.P
    q = P[1] - t.c.origin[1]
    lv = 3.6 + 0.4 * t.up + 0.4 * K.noise(P, 1.8, 71)
    if abs(q % 2.0) < 0.5:
        lv -= 1.1      # rings
    if t.edge_side:
        lv -= 0.5
    return K.lv_col(lv, SOFT, t.fi)


def lily(t):
    P = t.P
    x, z = P[0], P[2]
    rr = math.hypot(x, z)
    if rr > 6.9:
        return None
    ang = math.degrees(math.atan2(x, -z))
    if -14 < ang < 4 and rr > 0.8:
        return None    # the notch
    lv = 3.4 + 0.6 * K.noise(P, 2.4, 81)
    a = math.atan2(z, x)
    if (a * 7 / math.pi) % 1.0 < 0.16:
        lv += 0.8      # veins
    if rr > 6.0:
        lv -= 0.9
    if t.fi == 1:
        lv -= 1.2
    return K.lv_col(lv, LILY, None)


def sheets(m):
    """[(texture name, RGBA array)]: punt (bare, hull in oak) then one per boat wood."""
    out = [("punt", K.Paint(m, painter("oak")).base)]
    for w in WOODS:
        out.append(("punt_" + w, K.Paint(m, painter(w)).base))
    return out


# ------------------------------------------------------------------ clips
LEGS = [("l", 1), ("l", 2), ("l", 3), ("r", 1), ("r", 2), ("r", 3)]


def _upright(c, t_end=None, keys=None):
    """Hold the upright-hull offsets for a whole clip (ferry) or from t_end on."""
    for t in (keys or [0, c.length]):
        c.key("hull", "rot", [(t, (0, 0, -180))])
        c.key("hull", "pos", [(t, (0, FERRY_DROP, 0))])
        c.key("body", "pos", [(t, (0, BODY_SINK, 0))])


def clips():
    out = []
    # idle: carry, 4 s. Breath in the abdomen, a claw that drums the rim, eyes that look about on their own.
    c = Clip("idle", 4.0)
    c.wave("body", "pos", 1, 0.5, 1, 0)
    c.wave("body", "rot", 2, 1.2, 1, 90)
    c.wave("hull", "rot", 2, -1.6, 1, 60)
    c.wave("hull", "pos", 1, 0.3, 1, 30)
    c.wave("abdomen", "scale", 0, 0.05, 2, 0)
    c.wave("abdomen", "scale", 2, 0.05, 2, 0)
    c.key("eye_l1", "rot", [(0, (0, 0, 0)), (0.9, (0, 14, 0)), (1.6, (0, 14, 0)), (2.2, (0, -8, 0)), (3.3, (0, -8, 0)), (4.0, (0, 0, 0))])
    c.key("eye_l2", "rot", [(0, (0, 0, 0)), (1.0, (10, 0, 0)), (2.4, (-6, 0, 0)), (4.0, (0, 0, 0))])
    c.key("eye_r1", "rot", [(0, (0, 0, 0)), (0.5, (0, -10, 0)), (1.8, (0, -10, 0)), (2.6, (0, 16, 0)), (3.5, (0, 6, 0)), (4.0, (0, 0, 0))])
    c.key("eye_r2", "rot", [(0, (0, 0, 0)), (1.4, (-8, 0, 0)), (3.0, (8, 0, 0)), (4.0, (0, 0, 0))])
    c.key("claw_small_finger", "rot", [(0, (0, 0, 0)), (2.0, (0, 0, 0)), (2.15, (-28, 0, 0)), (2.3, (0, 0, 0)),
                                       (2.45, (-28, 0, 0)), (2.6, (0, 0, 0)), (2.75, (-28, 0, 0)), (2.9, (0, 0, 0)), (4.0, (0, 0, 0))])
    c.key("claw_small", "rot", [(0, (0, 0, 0)), (2.0, (0, 0, 0)), (2.2, (6, 0, 0)), (2.9, (6, 0, 0)), (3.2, (0, 0, 0)), (4.0, (0, 0, 0))])
    c.wave("claw_big_finger", "rot", 0, -6, 1, 0, offset=-6)
    for i, (s, n) in enumerate(LEGS):
        c.wave("leg_%s%d" % (s, n), "rot", 2, 2.0 * (1 if s == "l" else -1), 1, 40 * i)
    c.wave("head", "rot", 0, 4, 2, 0)
    out.append(c)

    # walk: a sideways-leaning scuttle, alternating tripods, 0.8 s per cycle (played by limb swing).
    w = Clip("walk", 1.0)
    for s, n in LEGS:
        grp = (n + (0 if s == "l" else 1)) % 2
        ph = 0 if grp == 0 else 180
        sg = 1 if s == "l" else -1
        w.wave("leg_%s%d" % (s, n), "rot", 1, 14 * sg, 1, ph)            # swing fore/aft
        w.wave("leg_%s%d" % (s, n), "rot", 2, 6 * sg, 1, ph + 90, offset=3 * sg)   # lift knee
        w.wave("leg_%s%d_lower" % (s, n), "rot", 2, -5 * sg, 1, ph + 90)
    w.wave("body", "rot", 2, 2.5, 2, 0)
    w.wave("body", "pos", 1, 0.5, 2, 0)
    w.wave("hull", "rot", 2, -2.0, 2, 50)
    w.wave("hull", "rot", 0, 1.2, 1, 0)
    w.wave("eye_l1", "rot", 1, 4, 1, 30)
    w.wave("eye_r1", "rot", 1, -4, 1, 70)
    out.append(w)

    # board: 1.2 s once. The crab heaves the hull off its back, rolls it over the big claw's side and settles under it.
    b = Clip("board", 1.2, loop=False, blend=4)
    b.key("hull", "rot", [(0, (0, 0, 0)), (0.25, (6, 0, 8)), (0.55, (0, 0, -70)), (0.85, (-3, 0, -165)),
                          (1.0, (0, 0, -186)), (1.2, (0, 0, -180))])
    b.key("hull", "pos", [(0, (0, 0, 0)), (0.25, (0, -3, 0)), (0.55, (-4, -8, 0)), (0.85, (-2, -3, 0)),
                          (1.0, (0, FERRY_DROP + 0.8, 0)), (1.2, (0, FERRY_DROP, 0))])
    b.key("body", "pos", [(0, (0, 0, 0)), (0.25, (0, 1, 0)), (0.55, (0, 0, 0)), (0.9, (0, BODY_SINK + 0.6, 0)),
                          (1.2, (0, BODY_SINK, 0))])
    b.key("body", "rot", [(0, (0, 0, 0)), (0.25, (-8, 0, 4)), (0.55, (-4, 0, -10)), (0.9, (0, 0, 0)), (1.2, (0, 0, 0))])
    b.key("claw_big_arm", "rot", [(0, (0, 0, 0)), (0.3, (-30, 0, -25)), (0.6, (-55, 0, -30)), (0.95, (-10, 0, 0)), (1.2, (-12, 0, 0))])
    b.key("claw_small_arm", "rot", [(0, (0, 0, 0)), (0.3, (-25, 0, 20)), (0.6, (-15, 0, 10)), (1.2, (-12, 0, 0))])
    b.key("claw_big_finger", "rot", [(0, (0, 0, 0)), (0.5, (-30, 0, 0)), (0.95, (0, 0, 0))])
    b.key("eye_l1", "rot", [(0, (0, 0, 0)), (0.4, (0, 0, 0)), (0.6, (30, 0, 0)), (1.0, (0, 0, 0))])
    b.key("eye_r1", "rot", [(0, (0, 0, 0)), (0.4, (0, 0, 0)), (0.65, (30, 0, 0)), (1.05, (0, 0, 0))])
    for s, n in LEGS:
        sg = 1 if s == "l" else -1
        b.key("leg_%s%d" % (s, n), "rot", [(0, (0, 0, 0)), (0.25, (0, 0, -8 * sg)), (0.6, (0, 0, 6 * sg)), (1.2, (0, 0, 14 * sg))])
        b.key("leg_%s%d_lower" % (s, n), "rot", [(0, (0, 0, 0)), (0.6, (0, 0, 0)), (1.2, (0, 0, 22 * sg))])
    out.append(b)

    # ferry: 3 s loop, hull upright on the crab's back, legs paddling underneath, a slow river rock.
    f = Clip("ferry", 3.0)
    _upright(f)
    f.wave("hull", "rot", 2, 2.0, 1, 0)
    f.wave("hull", "rot", 0, 1.0, 1, 90)
    f.wave("hull", "pos", 1, 0.4, 2, 0)
    f.wave("body", "pos", 1, 0.5, 2, 30)
    f.key("claw_big_arm", "rot", [(0, (-12, 0, 0)), (3.0, (-12, 0, 0))])
    f.key("claw_small_arm", "rot", [(0, (-12, 0, 0)), (3.0, (-12, 0, 0))])
    for i, (s, n) in enumerate(LEGS):
        sg = 1 if s == "l" else -1
        f.key("leg_%s%d" % (s, n), "rot", [(0, (0, 0, 14 * sg)), (3.0, (0, 0, 14 * sg))])
        f.wave("leg_%s%d" % (s, n), "rot", 1, 22 * sg, 2, 60 * n)
        f.key("leg_%s%d_lower" % (s, n), "rot", [(0, (0, 0, 22 * sg)), (3.0, (0, 0, 22 * sg))])
        f.wave("leg_%s%d_lower" % (s, n), "rot", 2, 12 * sg, 2, 60 * n + 90)
    f.wave("eye_l1", "rot", 1, 8, 1, 0)
    f.wave("eye_r1", "rot", 1, -10, 1, 120)
    out.append(f)

    # bare: 4 s loop, no hull. Crouched under the lily pad, claws up by the face, the soft tail curling.
    e = Clip("bare", 4.0)
    e.key("body", "pos", [(0, (0, 1.5, 0)), (4.0, (0, 1.5, 0))])
    e.wave("body", "pos", 1, 0.3, 1, 0)
    e.key("claw_big_arm", "rot", [(0, (-35, 0, 10)), (4.0, (-35, 0, 10))])
    e.key("claw_small_arm", "rot", [(0, (-30, 0, -10)), (4.0, (-30, 0, -10))])
    e.wave("claw_big_finger", "rot", 0, -10, 1, 0, offset=-10)
    e.wave("abdomen", "rot", 0, 6, 1, 0)
    e.wave("abdomen_tip", "rot", 0, -10, 1, 40)
    e.wave("lily", "rot", 2, 3, 1, 90)
    e.key("eye_l1", "rot", [(0, (0, 0, 0)), (1.2, (0, 22, 0)), (2.0, (0, 22, 0)), (2.8, (0, -6, 0)), (4.0, (0, 0, 0))])
    e.key("eye_r1", "rot", [(0, (0, 0, 0)), (0.8, (0, -18, 0)), (2.4, (0, -18, 0)), (3.2, (0, 10, 0)), (4.0, (0, 0, 0))])
    for i, (s, n) in enumerate(LEGS):
        e.wave("leg_%s%d" % (s, n), "rot", 2, 2.5 * (1 if s == "l" else -1), 1, 50 * i, offset=-5 * (1 if s == "l" else -1))
    out.append(e)
    return out


VIS = {"carry": {"lily": False}, "ferry": {"lily": False}, "bare": {"hull": False}}


def renders(m, tex, clips_):
    """[(title, image)] for the review sheet."""
    cl = {c.name: c for c in clips_}
    P = lambda layers, vis: K.pose_of(m, layers, vis)  # noqa: E731
    water = (22.0, (54, 92, 110, 150))
    shots = []
    pc = P([(cl["idle"], 0.6, 1)], VIS["carry"])
    shots.append(("Punt, carrying (oak)", K.shot([(m, tex["punt_oak"], pc, (0, 0, 0))], yaw=-38, pitch=16, px=8)))
    shots.append(("Punt, front", K.shot([(m, tex["punt_spruce"], pc, (0, 0, 0))], yaw=0, pitch=8, px=8)))
    for tt in (0.3, 0.55, 0.85):
        shots.append(("Boarding %.2f s" % tt, K.shot([(m, tex["punt_birch"], P([(cl["board"], tt, 1)], VIS["carry"]), (0, 0, 0))],
                                                       yaw=-20, pitch=10, px=6, water=water)))
    pf = P([(cl["ferry"], 0.4, 1)], VIS["ferry"])
    shots.append(("Ferry on the water", K.shot([(m, tex["punt_cherry"], pf, (0, 0, 0))], yaw=-38, pitch=18, px=8, water=water)))
    pr = K.player_model()
    shots.append(("Ferry with rider", K.shot([(m, tex["punt_dark_oak"], pf, (0, 0, 0)),
                                              (pr, K.solid_tex((96, 120, 150)), K.sit_pose(pr), (0, -2.9, 1))],
                                             yaw=-60, pitch=10, px=5, size=(560, 520), water=water)))
    pb_ = P([(cl["bare"], 1.0, 1)], VIS["bare"])
    shots.append(("Bare, under a lily pad", K.shot([(m, tex["punt"], pb_, (0, 0, 0))], yaw=-38, pitch=20, px=9)))
    return shots
