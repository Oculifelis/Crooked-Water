"""Shared-scale lineup of the five Crooked Water creatures beside a player and a boat.

Each creature sits on its own in-game waterline: the shots lay one water surface at y 22 and lift or drop each model
so that its waterline lands on it. Kilnmouth stands on the bed in the shallows.
"""
import math

import cwkit as K
import boxrender as br

WATER = 22.0
WCOL = (54, 92, 110, 150)


def _mob(name):
    mod = __import__(name)
    m = mod.build()
    clips = {c.name: c for c in mod.clips()}
    tex = dict(mod.sheets(m))
    return mod, m, clips, tex


def _items():
    """[(model, tex, pose, waterline or None, z length)] left to right, front of every creature facing left."""
    out = []
    pm = K.player_model()
    out.append((pm, K.solid_tex((96, 120, 150)), None, None, 8))
    bm = K.boat_model()
    bp = br.Pose(bm)
    bp.rot_("b", 0, math.pi / 2, 0)
    out.append((bm, K.solid_tex((150, 112, 70)), bp, None, 30))
    mod, m, cl, tex = _mob("punt")
    out.append((m, tex["punt_oak"], K.pose_of(m, [(cl["ferry"], 0.4, 1)], mod.VIS["ferry"]), 22.0, 0))
    mod, m, cl, tex = _mob("hemstitch")
    out.append((m, tex["hemstitch"], K.pose_of(m, [(cl["idle"], 0.2, 1)]), 20.5, 0))
    mod, m, cl, tex = _mob("bobbin")
    out.append((m, tex["bobbin"], K.pose_of(m, [(cl["idle"], 0.4, 1)]), 19.8, 0))
    mod, m, cl, tex = _mob("kilnmouth")
    out.append((m, tex["kilnmouth"], K.pose_of(m, [(cl["idle"], 0.0, 1)], {"cup0": True, "cup1": True, "cup2": True}),
                None, 0))
    mod, m, cl, tex = _mob("longwake")
    out.append((m, tex["longwake"], K.pose_of(m, [(cl["idle"], 0.0, 1)]), mod.WATER, 0))
    return out


def _z_extent(m, pose):
    """Front and back z of the posed model (cube corners through the part matrices)."""
    mats = br.part_matrices(m, pose or br.Pose(m))
    lo, hi = 1e9, -1e9
    for i, p in enumerate(m.parts):
        M = mats[i]
        for c in p.cubes:
            o, s = c.origin, c.size
            for dx in (0, s[0]):
                for dy in (0, s[1]):
                    for dz in (0, s[2]):
                        v = M @ [o[0] + dx, o[1] + dy, o[2] + dz, 1.0]
                        lo, hi = min(lo, v[2]), max(hi, v[2])
    return lo, hi


def _layout(gap=6):
    items = _items()
    placed, z = [], 0.0
    for m, tex, pose, wl, _ in items:
        lo, hi = _z_extent(m, pose)
        dz = z - lo
        dy = 0.0 if wl is None else wl - WATER
        placed.append((m, tex, pose, (0, dy, dz)))
        z = dz + hi + gap
    mid = z / 2.0
    return [(m, t, p, (o[0], o[1], o[2] - mid)) for m, t, p, o in placed]


def shots():
    items = _layout()
    w = (WATER, WCOL, 130)
    return [
        ("Shared scale from the bank: player, boat, Punt, Hemstitch, Bobbin, Kilnmouth, Longwake",
         K.shot(items, yaw=-90, pitch=4, px=4, size=(1260, 345), ground=230, water=w)),
        ("Shared scale, 3/4 from above", K.shot(items, yaw=-62, pitch=24, px=3.6, size=(1260, 345), ground=200,
                                               water=w)),
    ]
