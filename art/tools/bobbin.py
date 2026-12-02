"""Bobbin: a tiny blue-green river fish with a red float bladder at the tail.

States (RiverMob pose stage): 0 surface float (tail up, head down, bladder above the water), 1 steal (nose to the
stolen hook), 2 reel window (rolled white belly up), 3 group dive or false dip.
Waterlines in model y: stage 0 about 19.8, steal about 19.7 (the hook sits 4.5 px above the origin), dive 14.6.
"""
import cwkit as K
import boxrender as br  # noqa: E402  (path set by cwkit)
from cwkit import Clip, Rig

NAME, CLS = "bobbin", "BobbinRig"
TEX_W, TEX_H = 64, 32
RULES = "../_toolkit/mobstyle/rules_deepwaters.json"
BY = 21.0   # body pivot


def build():
    r = Rig(NAME, TEX_W, TEX_H)
    r.bone("root", None, (0, 24, 0))
    r.bone("body", "root", (0, BY, 0))
    r.cube("body", (-1.5, -2, -2), (3, 4, 4), "scale")
    r.cube("body", (-1, 1.5, -1.5), (2, 1, 3), "belly")
    r.cube("body", (0, -4, -1), (0, 2, 3), "fin")                     # dorsal fin
    r.bone("head", "body", (0, BY, -2))
    r.cube("head", (-1.5, -1.5, -2), (3, 3, 2), "scale")
    r.cube("head", (-1, -0.5, -3), (2, 2, 1), "snout")
    r.cube("head", (-2, -1, -1.5), (4, 1, 1), "eye")
    r.bone("tail", "body", (0, BY, 2))
    r.cube("tail", (-1, -1.5, 0), (2, 3, 3), "scale")
    r.cube("tail", (-0.5, -1, 3), (1, 2, 1), "scale")
    r.bone("fluke", "tail", (0, BY, 4))
    r.cube("fluke", (0, -3, 0), (0, 6, 4), "fin")
    r.cube("fluke", (-0.5, -1, 0), (1, 2, 3), "scale")                # tail spine through the middle of the fin
    # the float: the tail spine runs on through the fork of the fluke into a red stalk and a bladder past the fin's
    # end, above the water when the fish hangs tail-up. Body, tail, spine, stalk and bladder form one line.
    r.bone("float", "fluke", (0, BY, 7))
    r.cube("float", (-0.5, -0.5, 0), (1, 1, 2), "stalk")
    r.cube("float", (-1, -1, 2), (2, 2, 2), "bladder", inflate=0.2)
    for side, sx in (("l", -1), ("r", 1)):
        nm = "fin_" + side
        r.bone(nm, "body", (1.5 * sx, BY + 1, -1), rot=(0, 0, -0.5 * sx))
        r.cube(nm, (0 if sx > 0 else -3, 0, 0), (3, 0, 2), "fin")
    r.m.pack()
    return r.m


BACK = K.ramp9("#06181a", "#0d2e31", "#14474a", "#1e6463", "#2c8379", "#46a28a", "#7cc4a2")
CREAM = K.ramp9("#3c3426", "#6c604a", "#a09276", "#cdc2a2", "#e9e0c4", "#f6efda", "#fffbee")
RED = K.ramp9("#2a0606", "#520c0a", "#7e1410", "#ac2216", "#d23a22", "#ec6a40", "#ffa880")
EYE = K.ramp9("#050505", "#101010", "#1e1a16", "#3a3026", "#6a5a40", "#c0a060", "#f4e0a0")
FIN = K.ramp9("#16302c", "#244a42", "#3a6a5c", "#568a78", "#78a894", "#a2c6b0", "#d2e6d4")


def texel(t):
    m, P = t.c.mat, t.P
    if m == "scale":
        # countershaded: dark teal back fading to cream under the lateral line
        side = t.fi in (2, 4)
        if t.fi == 1:
            return K.lv_col(4.0 + 0.3 * K.noise(P, 1.0, 5), CREAM, None)
        lv = 3.4 + 0.5 * t.up + 0.4 * K.noise(P, 1.2, 7)
        if (int(P[2] * 2) + int(P[1] * 2)) % 3 == 0:
            lv -= 0.6   # scale rows
        if side and P[1] > BY + 0.4:
            return K.lv_col(3.8 + 0.3 * K.noise(P, 1.0, 9), CREAM, t.fi)
        if side and abs(P[1] - (BY + 0.2)) < 0.5:
            lv += 1.2   # lateral line
        return K.lv_col(lv, BACK, t.fi)
    if m == "belly":
        return K.lv_col(4.4 + (0.4 if t.fi == 1 else 0) + 0.2 * K.noise(P, 1.0, 3), CREAM, None)
    if m == "snout":
        lv = 3.0 + 0.4 * t.up
        if t.fi == 3 and t.y >= t.hh - 1:
            return K.lv_col(1.5, BACK, None)    # mouth line
        return K.lv_col(lv, BACK, t.fi)
    if m == "eye":
        if t.fi in (2, 4):
            return K.lv_col(1.0, EYE, None)
        return K.lv_col(3.0, BACK, t.fi)
    if m == "stalk":
        return K.lv_col(3.0, RED, t.fi)
    if m == "bladder":
        lv = 4.0 + 0.7 * t.up + (0.9 if t.edge_top and t.fi >= 2 else 0) + 0.3 * K.noise(P, 1.0, 11)
        if t.fi == 0 and t.x == 0 and t.y == 0:
            lv = 6.6   # wet highlight
        if t.edge_bot and t.fi >= 2:
            lv -= 1.4
        return K.lv_col(lv, RED, t.fi)
    if m == "fin":
        # fan rays; cut the corners of the fluke and dorsal so they taper
        w, h = t.w, t.hh
        if t.c.size[1] == 6 and t.fi in (2, 4):          # fluke: forked
            u = t.x if t.fi == 4 else w - 1 - t.x
            if (u == 0 and t.y in (0, h - 1)) or (u >= 2 and h // 2 - 1 <= t.y <= h // 2):
                return None
        if t.c.size[1] == 2 and t.fi in (2, 4):          # dorsal: swept back
            u = t.x if t.fi == 4 else w - 1 - t.x
            if t.y == 0 and u == 0:
                return None
        # rays along the fin, darker at the root so the fin grows out of the body
        ray = (t.y if t.c.size[1] == 6 or t.c.size[1] == 2 else t.x) % 2
        lv = 3.0 + 0.5 * ray + 0.3 * K.noise(P, 0.8, 13)
        return K.lv_col(lv, FIN, None)
    return (255, 0, 255)


def sheets(m):
    return [("bobbin", K.Paint(m, texel, ao_skip=("fin", "eye")).base)]


# Rest poses per state (model space, degrees and px). Worked out so the parts sit on the in-game waterlines:
# float the bladder clears the surface at y 19.8, steal the snout reaches the hook at y 19.5.
FLOAT_ROT, FLOAT_POS = (82, 0, 0), (0, 2.5, 1.5)
STEAL_ROT, STEAL_POS = (-28, 0, 0), (0, -0.5, 4.5)
REEL_ROT, REEL_POS = (-6, 0, 180), (0, -1.2, 0)
DIVE_ROT, DIVE_POS = (46, 0, 0), (0, 2.0, 0)


def clips():
    out = []
    c = Clip("idle", 3.0)
    c.key("body", "rot", [(0, FLOAT_ROT), (3.0, FLOAT_ROT)])
    c.key("body", "pos", [(0, FLOAT_POS), (3.0, FLOAT_POS)])
    c.wave("body", "pos", 1, 0.5, 1, 0)
    c.wave("float", "rot", 2, 6, 1, 60)
    c.wave("fluke", "rot", 1, 10, 2, 90)
    c.wave("tail", "rot", 1, 4, 2, 30)
    c.wave("fin_l", "rot", 2, 8, 2, 0)
    c.wave("fin_r", "rot", 2, -8, 2, 0)
    out.append(c)

    s = Clip("swim", 2.0)
    s.wave("head", "rot", 1, 7, 2, 0)
    s.wave("body", "rot", 1, 5, 2, 330)
    s.wave("tail", "rot", 1, 12, 2, 280)
    s.wave("fluke", "rot", 1, 22, 2, 250)
    s.wave("float", "rot", 1, 9, 2, 240)
    s.wave("fin_l", "rot", 2, 10, 2, 0)
    s.wave("fin_r", "rot", 2, -10, 2, 0)
    out.append(s)

    st = Clip("steal", 1.0)
    st.key("body", "rot", [(0, STEAL_ROT), (1.0, STEAL_ROT)])
    st.key("body", "pos", [(0, STEAL_POS), (1.0, STEAL_POS)])
    st.wave("head", "rot", 0, 6, 2, 0)          # tugging nips at the hook
    st.wave("tail", "rot", 1, 16, 2, 90)
    st.wave("fluke", "rot", 1, 20, 2, 60)
    st.wave("float", "rot", 0, 10, 1, 0)
    out.append(st)

    rl = Clip("reel", 1.0, blend=3)
    rl.key("body", "rot", [(0, REEL_ROT), (1.0, REEL_ROT)])
    rl.key("body", "pos", [(0, REEL_POS), (1.0, REEL_POS)])
    rl.wave("fluke", "rot", 1, 6, 1, 0)
    rl.wave("fin_l", "rot", 2, 20, 2, 0)
    rl.wave("fin_r", "rot", 2, -20, 2, 0)
    out.append(rl)

    d = Clip("dive", 0.8, blend=3)
    d.key("body", "rot", [(0, DIVE_ROT), (0.8, DIVE_ROT)])
    d.key("body", "pos", [(0, DIVE_POS), (0.8, DIVE_POS)])
    d.key("float", "rot", [(0, (0, 35, 0)), (0.8, (0, 35, 0))])     # bladder folds aside as it pulls under
    d.wave("tail", "rot", 1, 22, 2, 0)
    d.wave("fluke", "rot", 1, 28, 2, 300)
    out.append(d)
    return out


def renders(m, tex, clips_):
    cl = {c.name: c for c in clips_}
    T = tex["bobbin"]
    out = []
    P = lambda n, t: K.pose_of(m, [(cl[n], t, 1)])  # noqa: E731
    out.append(("Bobbin, swimming 3/4", K.shot([(m, T, None, (0, 0, 0))], yaw=-40, pitch=16, px=22, size=(420, 345),
                                              ground=250)))
    out.append(("Float, bladder above water", K.shot([(m, T, P("idle", 0.4), (0, 0, 0))], yaw=-70, pitch=8, px=17,
                                                     size=(420, 345), ground=250, water=(19.8, (54, 92, 110, 150)))))
    hook = hook_model()
    out.append(("Steal, nose on the hook", K.shot([(m, T, P("steal", 0.3), (0, 0, 0)),
                                                   (hook, K.solid_tex((200, 200, 200)), None, (0, 0, 0))],
                                                  yaw=-70, pitch=8, px=17, size=(420, 345), ground=250,
                                                  water=(19.7, (54, 92, 110, 150)))))
    out.append(("Reel window, white belly up", K.shot([(m, T, P("reel", 0.3), (0, 0, 0))], yaw=-40, pitch=34, px=19,
                                                      size=(420, 345), ground=250, water=(19.7, (54, 92, 110, 150)))))
    out.append(("Dive, under the surface", K.shot([(m, T, P("dive", 0.2), (0, 0, 0))], yaw=-70, pitch=8, px=17,
                                                  size=(420, 345), ground=250, water=(14.6, (54, 92, 110, 150)))))
    # close-ups of the tail-to-float joint in every pose, centred on the stalk
    for title, n, t in (("Joint close-up, float", "idle", 0.4), ("Joint close-up, swimming", "swim", 0.5),
                        ("Joint close-up, steal", "steal", 0.3), ("Joint close-up, reel window", "reel", 0.3),
                        ("Joint close-up, dive", "dive", 0.2)):
        pose = P(n, t)
        mats = br.part_matrices(m, pose)
        fi = [p.name for p in m.parts].index("float")
        c = mats[fi] @ [0.0, 0.0, 1.0, 1.0]
        off = (-c[0], 24.0 - c[1], -c[2])
        out.append((title, K.shot([(m, T, pose, off)], yaw=-55, pitch=22, px=34, size=(420, 345), ground=172)))
    return out


def hook_model():
    h = K.Model("hook", 16, 16)
    h.part("h", None, (0, 0, 0))
    h.cube("h", (-0.5, 18.5, -0.5), (1, 1, 1), "x")
    h.cube("h", (-0.25, 8, -0.25), (0, 10, 0), "x", inflate=0.25)
    return h
