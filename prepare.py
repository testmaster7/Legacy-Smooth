"""Rebuild dependencies locally. Requires Java 21, Python 3 and curl."""
from pathlib import Path
import json, subprocess, hashlib, zipfile
def fetch(name,url,digest):
    p=Path('deps')/name
    p.parent.mkdir(exist_ok=True,parents=True)
    if not p.exists():
        subprocess.run(['curl','-fLsS','--retry','2',url,'-o',str(p)],check=True)
    if hashlib.sha256(p.read_bytes()).hexdigest()!=digest:
        raise ValueError('File does not match pinned hash: '+name)
for name,entry in json.load(open('dependencies.json')).items():
    fetch(name,*entry)
with zipfile.ZipFile('deps/inter.jar') as z:
    Path('deps/inter').write_bytes(z.read('mappings/mappings.tiny'))
with zipfile.ZipFile('deps/loader.jar') as z:
    Path('deps/extras.jar').write_bytes(z.read('META-INF/jars/mixinextras-fabric-0.5.0.jar'))
subprocess.run(['java','-Xmx1400M','-jar','tiny.jar','client.jar','game.jar','inter','official','intermediary','--ignoreConflicts'],cwd='deps',check=True)
