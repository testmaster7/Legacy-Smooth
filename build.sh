set -eu
outdir=$(mktemp -d ./build-XXXXXXXX)
mkdir -p "$outdir" tests
java -m jdk.compiler/com.sun.tools.javac.Main -proc:none -source 21 -target 21 -cp "deps/game.jar:deps/mods/modmenu.jar:deps/loader.jar:deps/mixin.jar:deps/extras.jar:$(echo deps/lib/*.jar | tr ' ' ':')" -d "$outdir" $(find src -name '*.java')
java -m jdk.compiler/com.sun.tools.javac.Main -cp "$outdir" -d tests test/Checks.java
java -ea -cp "$outdir":tests Checks
python3 - "$outdir" <<'PY'
from pathlib import Path
import zipfile,sys
with zipfile.ZipFile('Legacy-Smooth-3.0.0-1.21.11.jar','w',8) as z:
 for d in [sys.argv[1],'resources']:
  for p in sorted(Path(d).rglob('*')):
   if p.is_file(): z.write(p,p.relative_to(d))
PY
