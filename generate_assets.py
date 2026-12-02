"""Regenerate Crooked Water's pixel textures and JSON assets with Python 3."""
import json
import random
import struct
import zlib
from pathlib import Path

ROOT = Path(__file__).parent / "src" / "main" / "resources"
MOD = "crooked_water"


def save(path, data):
    target = ROOT / path
    target.parent.mkdir(parents=True, exist_ok=True)
    target.write_text(json.dumps(data, indent=2) + "\n", encoding="utf-8")


def png(path, width, height, pixel):
    def chunk(kind, contents):
        return struct.pack(">I", len(contents)) + kind + contents + struct.pack(">I", zlib.crc32(kind + contents))

    raster = bytearray()
    for y in range(height):
        raster.append(0)
        for x in range(width):
            raster.extend(pixel(x, y))
    target = ROOT / "assets" / MOD / "textures" / path
    target.parent.mkdir(parents=True, exist_ok=True)
    target.write_bytes(
        b"\x89PNG\r\n\x1a\n"
        + chunk(b"IHDR", struct.pack(">IIBBBBB", width, height, 8, 6, 0, 0, 0))
        + chunk(b"IDAT", zlib.compress(raster, 9))
        + chunk(b"IEND", b"")
    )


def rgb(code):
    return tuple(bytes.fromhex(code))


def color(code, shade=0):
    return (*[max(0, min(255, c + shade)) for c in rgb(code)], 255)


PALETTES = {
    "punt": "c67466 e99d83 252435 895d3d b78753 5a8f3b",
    "hemstitch": "515d3c e1dcb0 aaa46e 505439 e5e7ad 7d7953",
    "bobbin": "537b78 f6edd1 db302c 30474d 8e391b 69512d",
    "kilnmouth": "b55c29 e09647 72372c f8d8a2 ec4c2d 8b877f",
    "longwake": "344751 516867 222f38 b9ba9a 685b4b ae6f3a",
}
WOODS = {
    "oak": ("91643d", "ba935c"),
    "spruce": ("60432d", "805735"),
    "birch": ("a78d56", "d5bc85"),
    "jungle": ("946c54", "b88467"),
    "acacia": ("a55736", "ce7548"),
    "cherry": ("a87373", "e6aeab"),
    "dark_oak": ("3f2c1f", "67482e"),
    "mangrove": ("69312a", "99503d"),
    "bamboo": ("a49342", "cdb960"),
}


def creature(name, palette, family):
    rng = random.Random(96)
    def texel(x, y):
        zone = y // 80
        row = y % 80
        base = palette[zone]
        shade = rng.choice((-5, -2, 0, 0, 0, 3, 5))
        if family == "punt" and zone in (3, 4):
            shade += (-14 if row % 4 == 0 else 4) + (4 if (x + row // 4) % 13 < 5 else -3)
            if x % 14 == 1 and row % 5 == 2:
                shade -= 18
        elif family == "longwake" and zone in (0, 1, 2):
            shade += 6 if (x // 3 + row // 2) % 9 == 0 else -3
            if row % 21 in (4, 5, 6):
                shade -= 6
        elif family == "hemstitch" and zone == 0:
            if (x + row * 3) % 13 <= 2:
                shade -= 15
        elif family == "kilnmouth" and zone in (0, 1):
            if ((x // 2) * 5 + row // 2) % 13 in (0, 1):
                shade += 15
        if family == "punt" and zone == 2 and x in (3, 4) and row in (3, 4):
            return color("f5e4b5")
        if family == "kilnmouth" and zone == 2 and x in (3, 4) and row in (2, 3):
            return color("ffce64")
        return color(base, shade)
    png(f"entity/{name}.png", 160, 480, texel)


for name, palette in PALETTES.items():
    creature(name, palette.split(), name)
for wood, boards in WOODS.items():
    palette = PALETTES["punt"].split()
    palette[3:5] = boards
    creature(f"punt_{wood}", palette, "punt")


def icon(name, palette, rows):
    png(f"item/{name}.png", 16, 16, lambda x, y:
        (0, 0, 0, 0) if rows[y][x] == "." else color(palette[int(rows[y][x])]))


icon("silk_span", ["244847", "81aba0", "bfdfbf", "f2f5d4"], (
    "................", "...........00...", "..........0130..", "..000....0120...",
    ".01210..0120....", ".0232101220.....", "..01122210......", ".....022210.....",
    ".....0123210....", "....01210010....", "...01320........", "..01320.........",
    ".01320..........", "..010...........", "...0............", "................",
))
icon("soft_cup", ["434341", "746f64", "a59c89", "beb8a4"], (
    "................", "................", "................", ".....00000......",
    "....0333330.....", "...031111230....", "...031001230....", "...032223230....",
    "...02222320.....", "....0222110.....", "....0222110.....", ".....01210......",
    "......000.......", "................", "................", "................",
))
icon("waterlogged_parcel", ["34382d", "754c36", "ac8154", "d7c38a", "7c9f94"], (
    "................", "................", "......00........", ".....034000.....",
    "....02322110....", "...0232222110...", "..023222223110..", "..023222231210..",
    "..023222231110..", "..023333333110..", "..012222231110..", "..012222231110..",
    "...0441121110...", "....00000000....", "................", "................",
))

for name, tint in {"dock_wood": "78583e", "dock_brass": "b59254", "pot_glaze": "ada99f",
                   "pot_mouth": "432d29", "pot_tooth": "f6deae"}.items():
    png(f"block/{name}.png", 16, 16, lambda x, y: color(tint,
        (-17 if x % 5 == 0 else 4 if x % 5 == 1 else 0) + (6 if (x * 5 + y * 7) % 14 < 4 else -3)))

faces = ("down", "up", "north", "south", "west", "east")


def element(start, stop, material, tinted=False):
    face = {"texture": "#" + material}
    if tinted:
        face["tintindex"] = 0
    return {"from": start, "to": stop, "faces": {direction: face for direction in faces}}


for name in ("slip_post", "gulp_pot", "wake_vane"):
    if name == "gulp_pot":
        textures = {key: f"{MOD}:block/pot_{key}" for key in ("glaze", "mouth", "tooth")}
        textures["particle"] = "#glaze"
        pieces = [
            element([3, 0, 3], [13, 3, 13], "glaze", True),
            element([2, 3, 2], [14, 9, 14], "glaze", True),
            element([4, 9, 4], [12, 11, 12], "glaze", True),
            element([4, 3, 0], [12, 8, 2], "mouth"),
            element([3, 2, 0], [13, 3, 2], "glaze", True),
            element([3, 8, 0], [13, 9, 2], "glaze", True),
            element([4, 6, 0], [6, 8, 1], "tooth"),
            element([10, 3, 0], [12, 5, 1], "tooth"),
        ]
    else:
        textures = {key: f"{MOD}:block/dock_{key}" for key in ("wood", "brass")}
        textures["particle"] = "#wood"
        pieces = [element([5, 0, 5], [11, 14, 11], "wood"),
                  element([4, 0, 4], [12, 3, 12], "wood")]
        if name == "slip_post":
            pieces += [element([3, 11, 4], [13, 14, 12], "brass"), element([5, 14, 5], [11, 16, 11], "wood")]
        else:
            pieces += [element([7, 14, 3], [9, 16, 14], "brass"), element([5, 13, 0], [11, 15, 4], "brass")]
    save(f"assets/{MOD}/models/block/{name}.json", {"parent": "minecraft:block/block", "textures": textures, "elements": pieces,
        "display": {"gui": {"rotation": [30, 225, 0], "scale": [0.8, 0.8, 0.8]},
                    "ground": {"translation": [0, 3, 0], "scale": [0.45, 0.45, 0.45]},
                    "firstperson_righthand": {"rotation": [0, 45, 0], "scale": [0.65, 0.65, 0.65]}}})
    save(f"assets/{MOD}/models/item/{name}.json", {"parent": f"{MOD}:block/{name}"})
    save(f"assets/{MOD}/blockstates/{name}.json", {"variants": {
        f"facing={direction}": {"model": f"{MOD}:block/{name}", **({"y": angle} if angle else {})}
        for direction, angle in zip(("north", "east", "south", "west"), (0, 90, 180, 270))}})
    save(f"data/{MOD}/loot_table/blocks/{name}.json", {"type": "minecraft:block", "pools": [
        {"rolls": 1, "entries": [{"type": "minecraft:item", "name": f"{MOD}:{name}"}],
         "conditions": [{"condition": "minecraft:survives_explosion"}]}]})

for item in ("soft_cup", "silk_span", "waterlogged_parcel"):
    save(f"assets/{MOD}/models/item/{item}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/{item}"}})

language = {
    "block.crooked_water.slip_post": "Slip Post", "block.crooked_water.gulp_pot": "Gulp Pot", "block.crooked_water.wake_vane": "Wake Vane",
    "item.crooked_water.soft_cup": "Soft Cup", "item.crooked_water.silk_span": "Silk Span",
    "item.crooked_water.waterlogged_parcel": "Waterlogged Parcel",
    "crooked_water.punt.offer_at_post": "Offer the Punt a boat beside a slip post.",
    "crooked_water.punt.link": "Use a fishing rod on a second slip post within 32 blocks.",
    "crooked_water.punt.blocked": "The Punt cannot find a clear crossing.",
    "crooked_water.punt.wait_at_post": "The Punt boards passengers at a landing.",
    "crooked_water.punt.board": "Use an empty hand to board.",
    "crooked_water.punt.linked": "The Punt is walking the new route.",
    "crooked_water.dock.no_punt": "No Punt answered this post.",
    "crooked_water.dock.silk_selected": "First post selected. Attach the span to a second post.",
    "crooked_water.dock.silk_alignment": "Use two clear, level posts in a straight line, two to six blocks apart.",
    "crooked_water.dock.silk_blocked": "Something is blocking the silk.",
    "crooked_water.dock.silk_linked": "Silk secured. This post pulses when a boat crosses.",
    "crooked_water.pot.clear": "Filter cleared.",
    "crooked_water.pot.filter": "Catches %s.",
}
rivers = ["minecraft:river", "minecraft:swamp", "minecraft:mangrove_swamp"]
for name, biomes, weight, group in (
    ("punt", rivers, 7, (1, 1)),
    ("hemstitch", rivers, 9, (1, 1)),
    ("bobbin", rivers, 22, (3, 6)),
    ("kilnmouth", ["minecraft:swamp", "minecraft:mangrove_swamp", "minecraft:river"], 10, (1, 1)),
    ("longwake", rivers, 5, (1, 1)),
):
    display = name.capitalize()
    language[f"entity.{MOD}.{name}"] = display
    language[f"item.{MOD}.{name}_spawn_egg"] = f"{display} Spawn Egg"
    save(f"assets/{MOD}/models/item/{name}_spawn_egg.json", {"parent": "minecraft:item/template_spawn_egg"})
    save(f"data/{MOD}/neoforge/biome_modifier/{name}.json", {
        "type": "neoforge:add_spawns", "biomes": biomes,
        "spawners": {"type": f"{MOD}:{name}", "weight": weight, "minCount": group[0], "maxCount": group[1]},
    })
    save(f"data/{MOD}/loot_table/entities/{name}.json", {"type": "minecraft:entity", "pools": []})

save(f"assets/{MOD}/lang/en_us.json", language)
save("data/minecraft/tags/entity_type/can_breathe_under_water.json",
     {"values": [f"{MOD}:{name}" for name in PALETTES]})
save(f"data/{MOD}/recipe/slip_post.json", {
    "type": "minecraft:crafting_shaped", "pattern": [" N ", " S ", "SSS"],
    "key": {"N": {"item": "minecraft:copper_ingot"}, "S": {"item": "minecraft:stick"}},
    "result": {"id": f"{MOD}:slip_post", "count": 2},
})
save(f"data/{MOD}/recipe/fire_soft_cup.json", {
    "type": "minecraft:campfire_cooking", "ingredient": {"item": f"{MOD}:soft_cup"},
    "result": {"id": f"{MOD}:gulp_pot"}, "experience": 0.1, "cookingtime": 300,
})
save("pack.mcmeta", {"pack": {"pack_format": 48, "description": "Crooked Water resources"}})
