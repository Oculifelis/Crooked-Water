"""Build the river bend demo and test fixture as a vanilla structure template."""
import gzip
import struct
from pathlib import Path

SOURCE = Path(__file__).parent / "src"
PALETTE = ["air", "stone", "mud", "water", "grass_block", "short_grass", "clay", "oak_log", "campfire"]


def number(value):
    return struct.pack(">i", value)


def string(value):
    encoded = value.encode()
    return struct.pack(">H", len(encoded)) + encoded


def compound(**tags):
    return b"".join(bytes([kind]) + string(name) + value for name, (kind, value) in tags.items()) + b"\0"


def items(kind, entries):
    entries = list(entries)
    return bytes([kind]) + number(len(entries)) + b"".join(entries)


def coordinates(*values):
    return 9, items(3, map(number, values))


def template(name, blocks, entities=(), source_set="main"):
    palette = (compound(Name=(8, string(f"minecraft:{block}"))) for block in PALETTE)
    placed = (compound(pos=coordinates(*pos), state=(3, number(PALETTE.index(block)))) for pos, block in blocks.items())
    root = compound(DataVersion=(3, number(3955)), size=coordinates(16, 7, 14),
                    palette=(9, items(10, palette)), blocks=(9, items(10, placed)), entities=(9, items(10, entities)))
    folder = SOURCE / source_set / "resources/data/crooked_water/structure"
    folder.mkdir(parents=True, exist_ok=True)
    (folder / f"{name}.nbt").write_bytes(gzip.compress(b"\x0a\x00\x00" + root, mtime=0))


bed = {}
for x in range(16):
    for z in range(14):
        for y in range(7):
            block = "air"
            if y == 0:
                block = "clay" if x >= 10 and z == 3 else "stone"
            if y == 1:
                block = "water" if 4 <= z <= 8 else "mud" if z in (3, 9) else "grass_block"
            bed[(x, y, z)] = block

template("test_bend", bed, source_set="riverTest")

demo = bed.copy()
for x, z in [(0, 2), (2, 3), (4, 9), (6, 3), (9, 9), (13, 3), (15, 10)]:
    demo[x, 2, z] = "short_grass"
demo[13, 2, 2] = "campfire"
demo[8, 2, 6] = "oak_log"


def creature(id_, x, y, z, extra=None):
    data = {"id": (8, string(f"crooked_water:{id_}"))}
    if extra:
        data.update(extra)
    return compound(
        pos=(9, items(6, (struct.pack(">d", value) for value in (x, y, z)))),
        blockPos=coordinates(int(x), int(y), int(z)),
        nbt=(10, compound(**data)),
    )


template("ferry_bend", demo, [
    creature("punt", 3.5, 2.0, 3.5),
    creature("hemstitch", 6.5, 1.7, 6.5),
    *[creature("bobbin", 5.1 + (i % 3) * 0.85, 1.6, 4.65 + i // 3 * 0.65) for i in range(6)],
    creature("kilnmouth", 12.5, 2.0, 3.5, {"Cups": (3, number(2))}),
])
