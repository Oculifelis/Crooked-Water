"""Hemstitch: a flat leaf-armoured bank insect lying across a channel, two ivory forelegs standing like reeds.

States (RiverMob pose stage): 0 idle, 1 windup (one second lift), 2 strike then three seconds belly-up.
The silk tripline runs along the model's x axis at about y 20.5 (drawn by the renderer as a thread, not by the model).
"""
import math

import numpy as np

import cwkit as K
from cwkit import Clip, Rig

NAME, CLS = "hemstitch", "HemstitchRig"
TEX_W, TEX_H = 128, 64
BODY_Y = 21.5


def build():
    r = Rig(NAME, TEX_W, TEX_H)
    r.bone("root", None, (0, 24, 0))
    r.bone("body", "root", (0, BODY_Y, 0))
    r.cube("body", (-4, -1.5, -4.5), (8, 3, 8), "under")            # thorax
    r.cube("body", (-5, -2.5, -5.5), (10, 1, 8), "shield")          # pronotum shield
    r.cube("body", (-3, 1.5, -3.5), (6, 1, 6), "belly")
    r.bone("head", "body", (0, BODY_Y, -5))
    r.cube("head", (-2.5, -1.5, -3), (5, 3, 3), "shield")
    r.cube("head", (-3.5, -2, -2.5), (7, 2, 2), "eye")
    r.cube("head", (-0.5, 0, -5), (1, 1, 2), "ivory")                # rostrum
    r.bone("abdomen", "body", (0, BODY_Y, 3.5))
    r.cube("abdomen", (-4.5, -1, 0), (9, 3, 9), "under")
    r.cube("abdomen", (-3, -0.5, 9), (6, 2, 3), "under")
    for side, sx in (("l", -1), ("r", 1)):
        nm = "leaf_" + side
        r.bone(nm, "body", (0.5 * sx, BODY_Y - 2.2, -2), rot=(0.05, -0.08 * sx, 0.12 * sx))
        x0 = -6 if sx < 0 else 0
        r.cube(nm, (x0, 0, 0), (6, 1, 12), "leaf")
        r.cube(nm, (x0 + (1 if sx < 0 else 1), 0.2, 12), (4, 1, 3), "leaf")
        r.cube(nm, (x0 + (2 if sx < 0 else 2), 0.4, 15), (2, 1, 2), "leaf")
    # the two needles: femur out to the side, tibia standing like a reed, thin tip
    for side, sx in (("l", -1), ("r", 1)):
        base = (3.5 * sx, BODY_Y - 0.5, -3.5)
        knee = (11 * sx, BODY_Y - 4, -4.5)
        wrist = (13.5 * sx, BODY_Y - 15, -5.5)
        tip = (14.5 * sx, BODY_Y - 25, -6)
        f = "fore_" + side
        r.seg(f, "body", base, knee, 2, 2, "ivory", xref=(0, sx, 0))
        L = int(round(np.linalg.norm(np.subtract(knee, base))))
        r.cube(f, (-1.5, L - 1.5, -1.5), (3, 3, 3), "knuckle")
        r.seg(f + "_tibia", f, knee, wrist, 2, 2, "ivory", xref=(1, 0, 0))
        r.seg(f + "_needle", f + "_tibia", wrist, tip, 1, 1, "needle", xref=(1, 0, 0))
        r.cube(f + "_needle", (-0.5 - 0.5 * sx, 0, -0.5), (1, 3, 1), "knuckle")   # barb at the wrist
    # small rear legs
    for side, sx in (("l", -1), ("r", 1)):
        for i, (hz, fz) in enumerate(((0.5, -1.5), (3.5, 8)), 1):
            hip, knee, foot = (4 * sx, BODY_Y + 0.5, hz), (8.5 * sx, BODY_Y - 0.8, hz + (fz - hz) * 0.5), (11 * sx, 24, fz)
            nm = "leg_%s%d" % (side, i)
            r.seg(nm, "body", hip, knee, 1, 1, "leg", xref=(0, sx, 0))
            r.seg(nm + "_lower", nm, knee, foot, 1, 1, "leg", xref=(0, sx, 0))
    r.m.pack()
    return r.m


OLIVE = K.ramp9("#0f140c", "#1d2614", "#2e3a1c", "#435024", "#5b6a2e", "#7c8a3c", "#a8ae5a")
IVORY = K.ramp9("#2c2620", "#5a4c3c", "#8c7a62", "#bca88a", "#ddd0b2", "#f2ead2", "#fffaec")
UNDER = K.ramp9("#2a241c", "#544632", "#86744e", "#b4a274", "#d6c89c", "#eee2bc", "#fbf4dc")
AMBER = K.ramp9("#0c0806", "#22140a", "#4a2a10", "#7c4a18", "#b47824", "#e2ac40", "#ffe08a")
MUD = K.ramp9("#16120c", "#2c2418", "#463a26", "#625236")


def texel(t):
    m, P = t.c.mat, t.P
    if m == "leaf":
        return leaf(t)
    if m == "shield":
        lv = 3.3 + 0.5 * t.up + 0.6 * K.pb.mottle(P, 21)
        if t.fi == 0 and abs(P[0]) < 0.6:
            lv -= 1.2
        if t.edge_top:
            lv += 0.8
        return K.lv_col(lv, OLIVE, t.fi)
    if m == "under":
        q = P[2]
        lv = 3.4 + 0.4 * t.up + 0.3 * K.noise(P, 1.5, 9)
        if abs(q % 2.0) < 0.5:
            lv -= 1.2
        if t.fi == 0:
            return K.lv_col(lv - 0.6, OLIVE, 0)
        return K.lv_col(lv, UNDER, t.fi)
    if m == "belly":
        lv = 3.8 + (-1.0 if abs(P[2] % 2) < 0.5 else 0) + 0.3 * K.noise(P, 1.2, 4)
        return K.lv_col(lv, UNDER, None)
    if m == "eye":
        lv = 2.6 + 0.5 * t.up
        if abs(P[0]) < 2.4:
            return K.lv_col(lv - 0.8, OLIVE, t.fi)
        if t.fi == 3 and t.y == 0:
            lv = 6.5
        return K.lv_col(lv, AMBER, t.fi)
    if m in ("ivory", "needle", "knuckle"):
        q = P[1] - t.c.origin[1]
        L = t.c.size[1]
        lv = 3.8 + 0.45 * t.up + 0.3 * K.noise(P, 1.4, 13)
        if m == "knuckle":
            lv = 2.4 + 0.5 * t.up + (0.9 if t.edge_top else 0)
        elif m == "needle":
            lv -= 1.6 * (q / max(L, 1))
            if q > L - 2:
                return K.lv_col(lv, AMBER, t.fi)
        else:
            if int(q) % 4 == 3:
                lv -= 1.0   # growth rings
            if t.edge_side and t.fi >= 2:
                lv += 0.5
        return K.lv_col(lv, IVORY, t.fi)
    if m == "leg":
        lv = 2.8 + 0.5 * t.up + (1.0 if (P[1] - t.c.origin[1]) < 1 else 0)
        return K.lv_col(lv, OLIVE, t.fi)
    return (255, 0, 255)


def leaf(t):
    P, c = t.P, t.c
    side = -1 if c.origin[0] < 0 else 1
    cx = c.origin[0] + c.size[0] / 2 if c.size[0] < 6 else (c.origin[0] + (c.size[0] - 1.5 if side < 0 else 1.5))
    if t.fi in (0, 1):
        dx = P[0] - (-4.5 if side < 0 else 4.5) if c.size[0] == 6 else P[0] - cx
        z = P[2]
        lv = 3.3 + 0.8 * K.noise(P, 2.6, 31) + 0.3 * K.noise(P, 1.1, 32)
        mid = abs(dx) < 0.5
        vein = abs((z + abs(dx) * 1.1) % 3.0) < 0.5
        if mid:
            lv += 1.3
        elif vein:
            lv += 0.7
        if K.noise(P, 1.7, 33) > 0.55:
            return K.lv_col(lv - 0.6, MUD, None)     # dried mud
        if t.fi == 1:
            return K.lv_col(lv - 1.4, OLIVE, 1)
        return K.lv_col(lv, OLIVE, 0)
    lv = 2.6 + (0.7 if t.edge_top else -0.4)
    return K.lv_col(lv, OLIVE, t.fi)


def sheets(m):
    return [("hemstitch", K.Paint(m, texel).base)]


def clips():
    out = []
    c = Clip("idle", 4.0)
    c.wave("body", "pos", 1, 0.52, 1, 0)
    c.wave("abdomen", "rot", 0, 2.0, 1, 40)
    c.wave("leaf_l", "rot", 2, -1.5, 1, 40)
    c.wave("leaf_r", "rot", 2, 1.5, 1, 40)
    # one needle tests the water, then the other copies it
    c.key("fore_l_tibia", "rot", [(0, (0, 0, 0)), (0.5, (-10, 0, 0)), (0.9, (-12, 0, 0)), (1.3, (0, 0, 0)), (4.0, (0, 0, 0))])
    c.key("fore_l_needle", "rot", [(0, (0, 0, 0)), (0.6, (18, 0, 0)), (1.0, (22, 0, 0)), (1.4, (0, 0, 0)), (4.0, (0, 0, 0))])
    c.key("fore_r_tibia", "rot", [(0, (0, 0, 0)), (1.6, (0, 0, 0)), (2.1, (-10, 0, 0)), (2.5, (-12, 0, 0)), (2.9, (0, 0, 0)), (4.0, (0, 0, 0))])
    c.key("fore_r_needle", "rot", [(0, (0, 0, 0)), (1.7, (0, 0, 0)), (2.2, (18, 0, 0)), (2.6, (22, 0, 0)), (3.0, (0, 0, 0)), (4.0, (0, 0, 0))])
    c.wave("fore_l", "rot", 0, 2.5, 1, 0)
    c.wave("fore_r", "rot", 0, 2.5, 1, 140)
    c.wave("head", "rot", 1, 3, 1, 90)
    out.append(c)

    w = Clip("walk", 1.0)
    for i, (s, n) in enumerate((("l", 1), ("l", 2), ("r", 1), ("r", 2))):
        sg = 1 if s == "l" else -1
        ph = 0 if (n + (s == "r")) % 2 else 180
        w.wave("leg_%s%d" % (s, n), "rot", 1, 21 * sg, 1, ph)
        w.wave("leg_%s%d_lower" % (s, n), "rot", 2, 2.4 * sg, 1, ph + 90)
    w.wave("body", "rot", 1, 2.3, 1, 0)
    w.wave("body", "pos", 1, 0.4, 2, 0)
    w.wave("fore_l", "rot", 0, 2.2, 1, 0)
    w.wave("fore_r", "rot", 0, 2.2, 1, 180)
    out.append(w)

    # Arm poses below were solved so the needle tips land where the shot needs them (right side; left mirrors z).
    # windup tips over the water ahead (+-8, 3, -17); snap tips cross at the silk (0, 19.5, -12);
    # release tips open (+-7, 12, -15); belly-up the needles point back to the sky.
    P = {"windup": ((6, -7), (1, 2), (55, 17)), "snap": ((-19, 0), (-5, 100), (55, 55)),
         "release": ((-38, 3), (19, 78), (55, 55)), "belly": ((-130, -51), (-64, 16), (0, 0))}

    def arm(key, side, j):
        x, z = P[key][j]
        return (x, 0, -z if side == "l" else z)

    joints = ("fore_%s", "fore_%s_tibia", "fore_%s_needle")
    # windup: one full second, both needles rise and lean in over the water, the body presses flat
    u = Clip("windup", 1.0, loop=False, blend=3)
    for sd in ("l", "r"):
        for j, jn in enumerate(joints):
            v = arm("windup", sd, j)
            u.key(jn % sd, "rot", [(0, (0, 0, 0)), (0.6, tuple(0.7 * q for q in v)), (1.0, v)])
    u.key("body", "pos", [(0, (0, 0, 0)), (1.0, (0, 0.8, 0))])
    u.key("body", "rot", [(0, (0, 0, 0)), (1.0, (4, 0, 0))])
    out.append(u)

    # strike: the needles snap shut across the silk, let go, and the hunter rolls belly-up for 3 s
    s = Clip("strike", 3.0, loop=False, blend=2)
    for sd in ("l", "r"):
        for j, jn in enumerate(joints):
            s.key(jn % sd, "rot", [(0, arm("windup", sd, j)), (0.1, arm("snap", sd, j)), (0.3, arm("release", sd, j)),
                                   (0.8, arm("belly", sd, j)), (3.0, arm("belly", sd, j))])
    s.key("body", "rot", [(0, (4, 0, 0)), (0.1, (0, 0, 0)), (0.3, (0, 0, 0)), (0.45, (0, 0, 70)), (0.65, (0, 0, 190)), (0.8, (0, 0, 180)),
                          (3.0, (0, 0, 180))])
    s.key("body", "pos", [(0, (0, 0.8, 0)), (0.1, (0, 0, 0)), (0.3, (0, -1, 0)), (0.55, (0, -2.5, 0)), (0.8, (0, -1.5, 0)), (3.0, (0, -1.5, 0))])
    s.wave("abdomen", "rot", 0, 4, 3, 0)
    for sd in ("l", "r"):
        for n in (1, 2):
            s.wave("leg_%s%d" % (sd, n), "rot", 0, 18, 6, 50 * n + (90 if sd == "r" else 0))
    out.append(s)
    return out


def renders(m, tex, clips_):
    cl = {c.name: c for c in clips_}
    T = tex["hemstitch"]
    water = (20.5, (54, 92, 110, 150))
    silk = silk_model()
    S = K.solid_tex((236, 236, 226))
    out = []
    pi = K.pose_of(m, [(cl["idle"], 0.2, 1)])
    out.append(("Hemstitch, idle 3/4", K.shot([(m, T, pi, (0, 0, 0))], yaw=-35, pitch=18, px=7)))
    out.append(("Idle at the waterline, silk across", K.shot([(m, T, pi, (0, 0, 0)), (silk, S, None, (0, 0, 0))],
                                                             yaw=-8, pitch=4, px=6, water=water)))
    out.append(("Windup, 1.0 s", K.shot([(m, T, K.pose_of(m, [(cl["windup"], 1.0, 1)]), (0, 0, 0)), (silk, S, None, (0, 0, 0))],
                                        yaw=-25, pitch=12, px=6, water=water)))
    out.append(("Snap at the silk, 0.1 s", K.shot([(m, T, K.pose_of(m, [(cl["strike"], 0.1, 1)]), (0, 0, 0)), (silk, S, None, (0, 0, 0))],
                                         yaw=-25, pitch=12, px=6, water=water)))
    out.append(("Recovery, belly up", K.shot([(m, T, K.pose_of(m, [(cl["strike"], 2.0, 1)]), (0, 0, 0))],
                                             yaw=-35, pitch=26, px=7, water=water)))
    return out


def silk_model():
    sm = K.Model("silk", 16, 16)
    sm.part("s", None, (0, 0, 0))
    sm.cube("s", (-44, 20.2, -0.25), (88, 1, 1), "x", inflate=-0.35)
    return sm
