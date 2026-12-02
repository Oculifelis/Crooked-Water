"""Export every Crooked Water creature from its spec.

    python art/tools/build_all.py [punt hemstitch ...] [--no-renders] [--no-check]

Writes art/models/<mob>.bbmodel, the entity sheets, <Mob>Rig.java, and (into art/renders/) review shots, the
contact sheet, the Bedrock pair the style checker reads, and each check report.
"""
import importlib
import os
import subprocess
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
import cwkit as K  # noqa: E402
import geo as geomod  # noqa: E402
import checks as pbchecks  # noqa: E402
from PIL import Image  # noqa: E402

MOBS = ["punt", "hemstitch", "bobbin", "kilnmouth", "longwake"]
RENDERS = os.path.join(K.ART, "renders")
MODELS = os.path.join(K.ART, "models")


def export(name, renders=True, check=True):
    mod = importlib.import_module(name)
    m = mod.build()
    clips = mod.clips()
    sheets = mod.sheets(m)
    tex = dict(sheets)
    for tname, arr in sheets:
        K.save_png(arr, os.path.join(K.TEX_DIR, tname + ".png"))
    K.bbmodel(m, sheets, clips, os.path.join(MODELS, name + ".bbmodel"), name)
    note = "art/models/%s.bbmodel (art/tools/%s.py)" % (name, name)
    src = K.java_rig(m, clips, mod.CLS, note)
    with open(os.path.join(K.JAVA_DIR, mod.CLS + ".java"), "w", encoding="utf-8", newline="\n") as f:
        f.write(src)
    cdir = os.path.join(RENDERS, "check")
    os.makedirs(cdir, exist_ok=True)
    gpath = os.path.join(cdir, name + ".geo.json")
    apath = os.path.join(cdir, name + ".animation.json")
    geomod.write(m, gpath, "geometry." + name)
    K.bedrock_anims(clips, name, apath)
    rep = pbchecks.report(m, sheets[0][1])
    lines = ["paint: %s" % rep]
    if check:
        cmd = [sys.executable, "../_toolkit/mobstyle/check.py", gpath, "--tex", os.path.join(K.TEX_DIR, sheets[0][0] + ".png"),
               "--anim", apath]
        if getattr(mod, "RULES", None):
            cmd += ["--rules", mod.RULES]
        p = subprocess.run(cmd, capture_output=True, text=True, creationflags=getattr(subprocess, "CREATE_NO_WINDOW", 0))
        lines.append(p.stdout.strip())
        if p.returncode not in (0, 1):
            lines.append(p.stderr.strip())
    with open(os.path.join(RENDERS, name + ".check.txt"), "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")
    shots = []
    if renders:
        for i, (title, img) in enumerate(mod.renders(m, tex, clips)):
            K.label(img, title)
            img.save(os.path.join(RENDERS, "%s_%02d.png" % (name, i)))
            shots.append((title, img))
    print("%s: %d bones, %d cubes, %d clips; %s" % (name, len(m.parts), sum(len(p.cubes) for p in m.parts), len(clips), rep))
    return shots


def contact(all_shots, path, cols=4, cell=(420, 345)):
    """Groups of shots in rows of cols cells; a group of wide shots (the lineup) gets one full-width row per shot."""
    W = cols * cell[0]

    def wide(shots):
        return shots and shots[0][1].width > cell[0] * 1.5

    def rows_h(shots):
        if wide(shots):
            return sum(int(img.height * W / img.width) for _, img in shots)
        return ((len(shots) + cols - 1) // cols) * cell[1]

    H = sum(rows_h(s) + 30 for _, s in all_shots)
    sheet = Image.new("RGBA", (W, H), (22, 24, 23, 255))
    y = 0
    for name, shots in all_shots:
        K.label(sheet, name.upper(), (10, y + 8))
        y += 30
        if wide(shots):
            for _, img in shots:
                h = int(img.height * W / img.width)
                sheet.paste(img.resize((W, h), Image.NEAREST), (0, y))
                y += h
            continue
        for i, (_, img) in enumerate(shots):
            im = img.copy()
            im.thumbnail(cell, Image.NEAREST)
            sheet.paste(im, ((i % cols) * cell[0], y + (i // cols) * cell[1]))
        y += rows_h(shots)
    sheet.save(path)
    return path


def main(argv):
    names = [a for a in argv if not a.startswith("--")] or MOBS
    allshots = []
    for n in names:
        allshots.append((n, export(n, "--no-renders" not in argv, "--no-check" not in argv)))
    if "--no-renders" not in argv and names == MOBS:
        import lineup
        extra = lineup.shots()
        for i, (title, img) in enumerate(extra):
            K.label(img, title)
            img.save(os.path.join(RENDERS, "lineup_%02d.png" % i))
        allshots.insert(0, ("lineup", extra))
        print(contact(allshots, os.path.join(RENDERS, "crooked-water-contact.png")))
    elif "--no-renders" not in argv:
        print(contact(allshots, os.path.join(RENDERS, "contact-%s.png" % "-".join(names))))


if __name__ == "__main__":
    main(sys.argv[1:])
