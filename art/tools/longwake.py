"""Longwake: a long blind slate-blue flood fish with a pale shovel jaw and baleen, five small black dorsal fins.

States (RiverMob pose stage): bit 0 carries a parcel between the baleen, stage >= 2 the jaw opens and it sneezes the
parcel out. The back rides just under the water at model y 20.6; only the five dorsal fins break the surface, each on
its own body segment so they bob apart like a row of ducks.
"""
import cwkit as K
from cwkit import Clip, Rig

NAME, CLS = "longwake", "LongwakeRig"
TEX_W, TEX_H = 256, 128
RULES = "../_toolkit/mobstyle/rules_deepwaters.json"
WATER = 20.6
TOP = 22.0     # line of the back
SEGS = ("tail1", "tail2", "tail3", "tail4")


def build():
    r = Rig(NAME, TEX_W, TEX_H)
    r.bone("root", None, (0, 24, 0))
    # --- body: a flat-backed barrel; segments shrink toward the tail, the belly line rises, the back stays level
    r.bone("body", "root", (0, 29, -6))
    r.cube("body", (-9, TOP - 29, -14), (18, 14, 22), "skin")          # y 22..36, z -20..2
    r.cube("body", (-7, 29 - 29 + 7, -12), (14, 1, 18), "belly")        # keel under the belly
    r.bone("head", "body", (0, 29, -20))
    r.cube("head", (-8, TOP + 1 - 29, -10), (16, 10, 10), "skin")      # skull y 23..33, z -30..-20
    r.bone("brow", "head", (0, 23.5, -27), rot=(0.32, 0, 0))
    r.cube("brow", (-7, 0, -3), (14, 4, 5), "skin")                     # sloped blind brow, smooth
    # baleen: spaced horn plates across the mouth front and along both sides, cut into strips in the paint
    r.bone("baleen", "head", (0, 32.5, -25))
    r.cube("baleen", (-7.5, 0, -5), (15, 3, 0), "baleen")
    r.cube("baleen", (-7.5, 0, -5), (0, 3, 10), "baleen")
    r.cube("baleen", (7.5, 0, -5), (0, 3, 10), "baleen")
    # the shovel jaw: broad and pale, hinged at the back of the mouth
    r.bone("jaw", "head", (0, 35.5, -19), rot=(0.05, 0, 0))
    r.cube("jaw", (-10, 0, -15), (20, 3, 15), "jaw")
    r.cube("jaw", (-8, 3, -12), (16, 1, 11), "jaw")
    r.bone("parcel", "jaw", (0, 35.9, -27))       # sits on the jaw, no gap
    r.cube("parcel", (-3, -3, -2), (6, 3, 4), "parcel")
    r.cube("parcel", (-3.5, -3.5, -0.5), (7, 1, 1), "twine")
    # gill covers: two separate planes a side, swept back
    for side, sx in (("l", -1), ("r", 1)):
        g = "gill_" + side
        r.bone(g, "head", (8 * sx, 28, -21), rot=(0, 0.32 * sx, 0))
        r.cube(g, (0, -4, 0), (0, 8, 3), "gill")
        r.cube(g, (0.6 * sx, -3.5, 2), (0, 7, 3), "gill")
        f = "pec_" + side
        r.bone(f, "body", (9 * sx, 33, -15), rot=(0.1, 0.3 * sx, 0.45 * sx))
        r.cube(f, (0 if sx > 0 else -9, 0, 0), (9, 0, 7), "fin")
    # tail: four segments that taper to a narrow wrist, then the fluke
    dims = ((15, 11, 10), (12, 9, 9), (8, 7, 8), (5, 4, 6))
    z = 2
    parent = "body"
    for i, (w, h, d) in enumerate(dims):
        nm = SEGS[i]
        top = TOP + 0.5 * i
        r.bone(nm, parent, (0, top + h / 2, z))
        r.cube(nm, (-w / 2, -h / 2, 0), (w, h, d), "skin")
        ph = dims[i - 1][1] if i else 14
        drop = (TOP + 0.5 * (i - 1) + ph if i else 36) - (top + h)
        ang = -max(drop, 0) / d
        r.bone("belly%d" % (i + 1), nm, (0, top + h, z), rot=(ang, 0, 0))
        r.cube("belly%d" % (i + 1), (-w / 2 + 1, -1, 0), (w - 2, 1 + int(round(max(drop, 0))), d), "skin")
        parent, z = nm, z + d
    r.bone("fluke", "tail4", (0, TOP + 1.5 + 2, z))
    r.cube("fluke", (0, -9, -1), (0, 18, 10), "fluke")
    r.cube("fluke", (-1, -2, -1), (2, 4, 3), "skin")
    # five small black dorsal fins, one per segment, each a little duck shape: body and a raised head
    hosts = (("body", -13), ("body", -3), ("tail1", 6), ("tail2", 15), ("tail3", 23))
    for i, (host, fz) in enumerate(hosts):
        nm = "dorsal%d" % i
        r.bone(nm, host, (0, TOP, fz))
        r.cube(nm, (-1, -2, -1), (2, 4, 4), "dorsal")
        r.cube(nm, (-1, -4, -1), (2, 2, 2), "dorsal")
    r.m.pack()
    return r.m


# ------------------------------------------------------------------ paint
SLATE = K.ramp9("#0a1018", "#16202c", "#243444", "#344a5e", "#4a6478", "#668294", "#90a8b4")
PALE = K.ramp9("#3a3c3c", "#626664", "#8e928a", "#b6b8aa", "#d6d4c2", "#ece8d6", "#fbf8ec")
HORN = K.ramp9("#1c1610", "#3a2e20", "#5e4c34", "#86704c", "#ae9668", "#d0bc90", "#eee0bc")
INK = K.ramp9("#020203", "#08080c", "#121218", "#1e1e26", "#2e2e38", "#46464e", "#686870")
PARCEL = K.ramp9("#241a10", "#46321c", "#6c4e2c", "#94703e", "#b89458", "#d4b47c", "#ecd6a8")
TWINE = K.ramp9("#2c2014", "#504028", "#7a643e", "#a48c5c", "#c8b282", "#e6d6ac")


def skin(t):
    """Slate back with darker flood mottling, a pale belly; smooth, no eyes."""
    P = t.P
    if t.fi == 1 or (t.fi >= 2 and P[1] > 31):
        lv = 3.8 + 0.3 * K.noise(P, 1.2, 3) + 0.2 * t.up
        if t.fi >= 2 and P[1] < 32:
            lv -= 0.6                                       # where the slate meets the belly
        return K.lv_col(lv, PALE, t.fi if t.fi >= 2 else 1)
    lv = (3.0 if t.fi == 0 else 3.7) + 1.0 * K.pb.mottle(P, 11) + 0.5 * K.noise(P, 3.0, 12)
    if t.fi >= 2 and t.edge_top:
        lv += 0.6
    if K.hsh(int(P[0]), int(P[1]), int(P[2]), 9) % 17 == 0:
        lv += 1.1                                           # pale scar flecks
    if t.fi >= 2 and abs(P[1] - 27.5) < 0.5 and K.axis_long(t.c) == 2:
        lv -= 0.7                                           # lateral line
    return K.lv_col(lv, SLATE, t.fi)


def texel(t):
    m, P = t.c.mat, t.P
    if m == "skin":
        return skin(t)
    if m == "belly":
        return K.lv_col(4.2 + 0.3 * K.noise(P, 1.2, 5) - (0.6 if t.edge_side else 0), PALE, t.fi)
    if m == "jaw":
        lv = 4.0 + 0.4 * t.up + 0.4 * K.noise(P, 1.5, 21)
        if t.fi == 0 and t.c.size[1] == 3:
            return K.lv_col(1.8 + 0.3 * K.noise(P, 2, 6), HORN, None)        # inside of the shovel
        if t.fi >= 2 and t.edge_top:
            lv += 0.7
        if t.fi == 3 and t.c.size[1] == 3 and t.y == 0:
            lv += 0.9                                                        # the lip of the shovel
        return K.lv_col(lv, PALE, t.fi)
    if m == "baleen":
        u = t.x
        if u % 3 == 2:
            return None                                                      # the gaps between plates
        lv = 3.6 + (0.9 if u % 3 == 0 else 0) - 0.6 * (t.y / max(t.hh - 1, 1))
        return K.lv_col(lv, HORN, None)
    if m == "gill":
        if t.fi in (2, 4) and t.x == t.w - 1 and t.y % 2 == 0:
            return None                                                      # frayed trailing edge
        lv = 3.0 + 0.5 * (1 - t.y / max(t.hh, 1)) + (0.8 if t.x == 0 else 0)
        return K.lv_col(lv, SLATE, None)
    if m == "fin":
        if t.fi in (0, 1) and t.y >= t.hh - 1 and t.x % 2 == 1:
            return None
        lv = 3.2 + (0.8 if t.x % 2 == 0 else 0) + 0.3 * K.noise(P, 1, 7)
        return K.lv_col(lv, SLATE, None)
    if m == "fluke":
        u, v, w, h = t.x, t.y, t.w, t.hh
        back = u if t.fi == 4 else w - 1 - u                                 # 0 at the wrist
        mid = abs(v - (h - 1) / 2)
        if back > 3 and mid < (back - 3) * 1.2:
            return None                                                      # the fork
        if back > 6 and mid > h / 2 - 1:
            return None
        lv = 3.0 + (0.9 if v % 2 == 0 else 0) + 0.4 * (back / w)
        return K.lv_col(lv, SLATE, None)
    if m == "dorsal":
        lv = 2.4 + 0.6 * t.up + (1.4 if t.edge_top and t.fi >= 2 else 0) + 0.2 * K.noise(P, 2, 15)
        if t.fi == 3 and t.c.size[2] == 2 and t.y == 0:
            lv += 1.2                                                        # wet glint on the leading edge
        return K.lv_col(lv, INK, None)
    if m == "parcel":
        lv = 3.6 + 0.5 * t.up + 0.4 * K.noise(P, 2.0, 25)
        if abs(P[0]) < 0.5:
            return K.lv_col(4.0 + 0.4 * t.up, TWINE, t.fi)                   # twine round the middle
        if t.edge_top or t.edge_bot:
            lv -= 0.7
        if K.hsh(int(P[0] * 2), int(P[1] * 2), int(P[2] * 2), 4) % 9 == 0:
            lv -= 1.0                                                        # water stains
        return K.lv_col(lv, PARCEL, t.fi)
    if m == "twine":
        return K.lv_col(3.8 + (0.8 if t.x % 2 == 0 else 0), TWINE, t.fi)
    return (255, 0, 255)


def sheets(m):
    return [("longwake", K.Paint(m, texel, ao_skip=("baleen", "gill", "fin", "fluke", "dorsal")).base)]


# ------------------------------------------------------------------ clips
FINS = ["dorsal%d" % i for i in range(5)]


def _wave_body(c, cycles, amp, lag, ks, bob=0.0):
    """Side-to-side wave travelling head to fluke; ks are the per-bone amplitude factors, the phase lags per bone."""
    chain = list(zip(["head", "body"] + list(SEGS) + ["fluke"], ks))
    for i, (b, k) in enumerate(chain):
        c.wave(b, "rot", 1, amp * k, cycles, -lag * i)
    for i, f in enumerate(FINS):
        # each fin pops up and dips on its own beat, like ducks on a swell
        c.wave(f, "pos", 1, 0.6 + 0.15 * (i % 2), cycles + (i % 2), 75 * i + 40 * (i % 3))
        c.wave(f, "rot", 0, 6, cycles, 60 * i)
    if bob:
        c.wave("body", "pos", 1, bob, cycles, 0)


def clips():
    out = []
    c = Clip("idle", 3.0)
    _wave_body(c, 1, 3.8, 35, (0.3, 0.4, 0.7, 1.1, 1.6, 2.45, 2.7))
    c.wave("jaw", "rot", 0, 2, 1, 0, offset=2)
    c.wave("gill_l", "rot", 1, -5, 2, 0)
    c.wave("gill_r", "rot", 1, 5, 2, 0)
    c.wave("pec_l", "rot", 2, 6, 1, 0)
    c.wave("pec_r", "rot", 2, -6, 1, 0)
    c.wave("body", "scale", 0, 0.02, 1, 0)
    out.append(c)

    s = Clip("swim", 2.0)
    _wave_body(s, 1, 7, 40, (0.5, 0.8, 1.0, 1.0, 1.0, 1.05, 2.6), bob=0.43)
    s.wave("pec_l", "rot", 2, 12, 1, 0)
    s.wave("pec_r", "rot", 2, -12, 1, 0)
    s.wave("gill_l", "rot", 1, -6, 1, 30)
    s.wave("gill_r", "rot", 1, 6, 1, 30)
    out.append(s)

    # sneeze, 1.2 s once: the jaw drops wide, a breath in, then the head snaps and the parcel shoots out.
    z = Clip("sneeze", 1.2, loop=False, blend=3)
    z.key("jaw", "rot", [(0, (0, 0, 0)), (0.3, (26, 0, 0)), (0.6, (30, 0, 0)), (0.72, (34, 0, 0)), (0.95, (22, 0, 0)),
                         (1.2, (20, 0, 0))])
    z.key("head", "rot", [(0, (0, 0, 0)), (0.3, (-8, 0, 0)), (0.6, (-14, 0, 0)), (0.7, (10, 0, 0)), (0.85, (4, 0, 0)),
                          (1.2, (0, 0, 0))])
    z.key("body", "rot", [(0, (0, 0, 0)), (0.6, (-3, 0, 0)), (0.72, (3, 0, 0)), (1.2, (0, 0, 0))])
    for side, sx in (("l", -1), ("r", 1)):
        z.key("gill_" + side, "rot", [(0, (0, 0, 0)), (0.55, (0, 14 * sx, 0)), (0.7, (0, 30 * sx, 0)),
                                      (0.9, (0, 4 * sx, 0)), (1.2, (0, 0, 0))])
    z.key("parcel", "pos", [(0, (0, 0, 0)), (0.68, (0, 0, 0)), (0.85, (0, -6, -9)), (1.2, (0, -8, -14))])
    z.key("parcel", "rot", [(0, (0, 0, 0)), (0.68, (0, 0, 0)), (1.2, (-40, 25, 0))])
    for f in FINS:
        z.key(f, "pos", [(0, (0, 0, 0)), (0.6, (0, -0.8, 0)), (0.75, (0, 0.6, 0)), (1.2, (0, 0, 0))])
    out.append(z)
    return out


# ------------------------------------------------------------------ renders
def renders(m, tex, clips_):
    cl = {c.name: c for c in clips_}
    T = tex["longwake"]
    P = lambda n, t, v=None: K.pose_of(m, [(cl[n], t, 1)], v)  # noqa: E731
    W = (WATER, (54, 92, 110, 150))
    empty = {"parcel": False}
    out = []
    out.append(("Longwake, loaded 3/4", K.shot([(m, T, P("idle", 0.0), (0, 2, 0))], yaw=-35, pitch=16, px=4.2,
                                               size=(420, 345), ground=230)))
    out.append(("From shore, five fins", K.shot([(m, T, P("swim", 0.3), (0, 0, 0))], yaw=-88, pitch=4, px=5,
                                                size=(420, 345), ground=200, water=W)))
    out.append(("Swimming, top", K.shot([(m, T, P("swim", 0.6), (0, 0, 0))], yaw=-90, pitch=80, px=4.5,
                                        size=(420, 345), ground=180)))
    out.append(("Jaw open, loaded", K.shot([(m, T, P("sneeze", 0.45), (0, 0, 0))], yaw=-30, pitch=4, px=6,
                                            size=(420, 345), ground=215)))
    out.append(("Jaw open, empty", K.shot([(m, T, P("sneeze", 0.45, empty), (0, 0, 0))], yaw=-30, pitch=4, px=6,
                                    size=(420, 345), ground=215)))
    out.append(("Sneeze, jaw open", K.shot([(m, T, P("sneeze", 0.6), (0, 0, 0))], yaw=-60, pitch=8, px=4.5,
                                           size=(420, 345), ground=200, water=W)))
    out.append(("Sneeze release", K.shot([(m, T, P("sneeze", 0.9), (0, 0, 0))], yaw=-60, pitch=8, px=4.5,
                                         size=(420, 345), ground=200, water=W)))
    return out
