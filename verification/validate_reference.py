"""Optional maintainer checks. Run from any directory with Python 3.
These checks DO NOT build an Android APK or execute an emulator.
"""
from pathlib import Path
import hashlib
import json
import re
import sys
import urllib.parse
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parent.parent


def check():
    errors = []
    manifest = json.loads((ROOT / "verification/ultimate-original-manifest.json").read_text(encoding="utf-8"))
    for item in manifest:
        p = ROOT / "ULTIMATE/EXAM_REFERENCE" / item["path"]
        if not p.is_file() or hashlib.sha256(p.read_bytes()).hexdigest() != item["sha256"]:
            errors.append("ULTIMATE mismatch: " + item["path"])

    xml_count = 0
    for p in (ROOT / "examples").rglob("*.xml"):
        try:
            ET.parse(p)
            xml_count += 1
        except ET.ParseError as e:
            errors.append(str(p.relative_to(ROOT)) + ": " + str(e))

    new_docs = list(ROOT.glob("*.md")) + list((ROOT / "guides").glob("*.md"))
    new_docs += list((ROOT / "examples").rglob("*.md"))
    new_docs += [ROOT / "ULTIMATE/INDEX.md", ROOT / "a5-source/README_WEB.md"]
    link_count = 0
    for p in new_docs:
        if not p.exists():
            errors.append("Missing document: " + str(p.relative_to(ROOT)))
            continue
        body = p.read_text(encoding="utf-8")
        # Ignore illustrative links inside fenced/inline code.
        tick = chr(96)
        fence = tick * 3
        body = re.sub("(?ms)^" + fence + ".*?^" + fence + r"\s*$", "", body)
        body = re.sub(tick + "[^" + tick + r"\n]+" + tick, "", body)
        for target in re.findall(r"(?<!!)\[[^\]]*\]\(([^)]+)\)", body):
            target = target.strip().split(' "')[0].strip("<>")
            if re.match(r"^[a-zA-Z][a-zA-Z0-9+.-]*:", target) or target.startswith("#"):
                continue
            path = urllib.parse.unquote(target.split("#")[0].split("?")[0])
            if not path:
                continue
            link_count += 1
            if not (p.parent / path).exists():
                errors.append(str(p.relative_to(ROOT)) + " -> missing " + path)

    for example in (ROOT / "examples").iterdir():
        app = example / "app/src/main"
        if not app.is_dir():
            continue
        defined = set()
        for p in (app / "res").rglob("*"):
            if not p.is_file():
                continue
            kind = p.parent.name.split("-")[0]
            if kind != "values":
                defined.add((kind, p.stem))
            if p.suffix == ".xml":
                body = p.read_text(encoding="utf-8")
                defined.update(("id", x) for x in re.findall(r"@\+id/([A-Za-z0-9_]+)", body))
                if kind == "values":
                    for element in ET.fromstring(body):
                        name = element.attrib.get("name")
                        resource_type = element.tag
                        if resource_type in ("string-array", "integer-array"):
                            resource_type = "array"
                        if name:
                            defined.add((resource_type, name))
        for p in app.rglob("*.java"):
            body = p.read_text(encoding="utf-8")
            for kind, name in re.findall(r"(?<![\w.])R\.(\w+)\.(\w+)", body):
                if (kind, name) not in defined:
                    errors.append(str(p.relative_to(ROOT)) + ": missing R." + kind + "." + name)
        for p in app.rglob("*.xml"):
            body = p.read_text(encoding="utf-8")
            for kind, name in re.findall(r"(?<!\+)@(?!(?:android):)(\w+)/([\w.]+)", body):
                if (kind, name) not in defined:
                    errors.append(str(p.relative_to(ROOT)) + ": missing @" + kind + "/" + name)

    secret = re.compile(r"sk-[A-Za-z0-9_.-]{18,}|AIza[0-9A-Za-z_-]{25,}|github_pat_[A-Za-z0-9_]{20,}|ghp_[A-Za-z0-9]{25,}|BEGIN (?:RSA |EC |OPENSSH )?PRIVATE KEY")
    secret_hits = []
    text_extensions = {".java", ".xml", ".gradle", ".kts", ".properties", ".md", ".json", ".txt", ".tsv"}
    for p in ROOT.rglob("*"):
        if p.is_file() and p.suffix in text_extensions:
            if secret.search(p.read_text(encoding="utf-8", errors="replace")):
                secret_hits.append(str(p.relative_to(ROOT)))
    errors.extend("Potential credential: " + name for name in secret_hits)
    result = {
        "ultimate_preserved_files": len(manifest),
        "new_xml_parsed": xml_count,
        "new_documents_checked": len(new_docs),
        "relative_links_checked": link_count,
        "credential_pattern_hits": len(secret_hits),
        "errors": errors,
        "scope": "Static reference checks only; not an Android build."
    }
    print(json.dumps(result, ensure_ascii=False, indent=2))
    return 1 if errors else 0


if __name__ == "__main__":
    sys.exit(check())
