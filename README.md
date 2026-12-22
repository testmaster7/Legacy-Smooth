# Legacy Smooth

**Fabric · Client-side · Minecraft Java 1.21.11**  
Made by testmaster7 · [Discord](https://discord.gg/1989xcpvp) · [Report a bug](https://github.com/testmaster7/Legacy-Smooth/issues)

Legacy Smooth reduces repeated work when Minecraft processes particles, looks up biomes, reads chunk data and measures text. It leaves your video settings, particle counts and combat controls alone.

## Install version 3.0.0

Choose one download. The pack already contains Legacy Smooth.

| Setup | Download | Installation |
| --- | --- | --- |
| Existing Fabric profile | [Standalone JAR](https://github.com/testmaster7/Legacy-Smooth/releases/download/v3.0.0/Legacy-Smooth-3.0.0-1.21.11.jar) | Remove older Legacy Smooth JARs and put this file in your mods folder. Requires Java 21 and Fabric Loader 0.18.4 or newer. |
| Fresh profile | [Modrinth pack](https://github.com/testmaster7/Legacy-Smooth/releases/download/v3.0.0/Legacy-Smooth-3.0.0-1.21.11.mrpack) | Import into a new profile. The launcher downloads 11 companion mods, including Sodium, Lithium, Exordium and Krypton. |

The standalone JAR is the best choice to keep your existing settings. Exordium can change HUD refresh timing in the pack.

## Settings and performance

Open **Mods → Legacy Smooth → Configure → Optimizations** with Mod Menu installed. Seven switches let you adjust particle collisions, rotation, lighting, text, biome sampling, visibility and chunk reads independently.

The 30-second comparison reports FPS, frame times, garbage collection and server-reported latency changes. In three local software-rendered tests, the particle collision loop allocated 41–54% less temporary memory. Average FPS changed little and slow frames were slightly worse. Results vary by setup.

[Full test results and compatibility](RESULTS.md) · [Release files and checksums](https://github.com/testmaster7/Legacy-Smooth/releases/tag/v3.0.0)

Legacy Smooth does not lower network ping or automate gameplay. Check your server or tier-list rules before competitive use. No anti-cheat approval is claimed.
## Build

Use Bash, curl, Python 3 and JDK 21. In the extracted source directory run `python3 prepare.py` and `bash build.sh`. Dependency hashes are pinned. Only src and resources enter the JAR. Checks.java runs during the build. The optional integration harness under test requires a dedicated Minecraft runtime, OSMesa and a separate Demo_World test save. Its display and automated scene code is excluded from the mod. The test harness changes settings, spawns particles and closes the game. Do not install it in a playing instance.
