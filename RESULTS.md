# Legacy Smooth 3.0.0 • Fabric 1.21.11

Made by testmaster7. Requires Java 21 and Fabric Loader 0.18.4 or later. The companion pack pins Loader 0.20.1.

## Install one way

- Existing instance — remove any older Legacy Smooth JAR and put the 3.0.0 JAR in mods. Keep your current performance mods. Mod Menu is optional.
- New instance — import the .mrpack as its own profile in a compatible launcher. It already includes Legacy Smooth. The launcher downloads the 11 named companion files from Modrinth. No settings, accounts or worlds are included. The manifest hashes match the test files. A launcher import was not exercised here.

## What changed

- Client particle movement checks a box covering the entire swept path plus a one-block margin. Only confirmed air skips the full shape query. A nonempty block, missing chunk, large sweep or out-of-bounds query takes the ordinary path. Results are shared within one particle tick only. A client setBlockState call disables reuse for the rest of that pass. This hook is inside particle movement and does not change player, crystal or projectile movement.
- Vanilla billboard particles reuse a rotation object, reset to identity before each draw. Short labels and stack counts now share the existing per-frame text width cache.
- Biome queries reuse per-corner noise offsets as well as the selected biome cell. The actual biome is read fresh. Large heap-buffer array reads, boolean frustum checks and per-batch particle light reuse remain enabled.
- Mods → Legacy Smooth → Configure → Optimizations has seven independent switches. They and the language persist in config/legacy-smooth.properties. Session temporarily bypasses optimizations. All seven start enabled. A custom renderer changing fonts or lighting within a pass, or a mod changing blocks during particle ticks outside normal world updates, can violate caching assumptions. Disable the related switch if needed.

No video settings, particle counts, input logic, combat timing, network scheduling or outgoing packets are changed by Legacy Smooth. Companion mods control their own settings. Exordium can refresh HUD elements less often. If maintaining your exact current appearance is the priority, use the standalone JAR in your existing profile.

## Measure on your PC

Warm up a scene. Select Session off and Measure 30 seconds. Repeat with Session on using the same settings, route and effects. Repeat in reverse order. Lower p95 and p99 are better. GC is JVM collection time. Tab is mean reported latency for your player. Δ is mean absolute change between updates and n is the number of updates. These are not network round-trip probes. This mod does not lower ISP latency or claim to fix Wi-Fi jitter. No live server, anti-cheat or MCTiers certification was tested. Check the rules for your specific test before using custom JARs.

## Measured results

Each run used Minecraft 1.21.11 on Linux with Java 21 and Mesa llvmpipe software rendering at 360 × 240. The local test used view and simulation distance 5, a 100-frame warmup and 100 totem particles added every four frames. Eight 80-frame windows alternated off, on, on, off twice. The same mod stayed installed. No active shader pack. The table shows average FPS and the median of four window p95 values per state, in milliseconds. Average FPS changed little and p95 was higher with the mod enabled in all three short runs. Small differences can be run-to-run noise. This is not a comparison against version 2 or a forecast for a gaming GPU.

| Profile | FPS off | FPS on | p95 off | p95 on |
| --- | ---: | ---: | ---: | ---: |
| Standalone | 27.10 | 26.87 | 46.83 | 49.87 |
| Companion pack | 28.27 | 28.28 | 45.32 | 46.51 |
| Expanded | 34.51 | 34.87 | 34.73 | 35.66 |

The separate particle collision workload ran 40,960 queries per repetition in a loaded world. The table gives median render-thread allocation during the final eight repetitions. This is temporary allocation in that loop only. It is not a reduction in total memory usage. Rotations, particle drawing and game-wide allocations are outside this measurement.

| Profile | Off | On | Reduction |
| --- | ---: | ---: | ---: |
| Standalone | 25.00 MB | 14.81 MB | 40.8% |
| Companion pack | 29.87 MB | 14.01 MB | 53.1% |
| Expanded | 26.40 MB | 12.24 MB | 53.6% |

Validation included 20,000 particle paths per world run, 50,000 noise comparisons, 50,000 sampled biome positions, 131,072 visibility boxes, short and repeated strings, big-endian and swapped input, slices and incomplete buffers. These checks do not establish pixel equivalence or support for every combination. The standard run exercised the settings page and persisted each switch. Authentication and update checks were unavailable offline.

## Tested companions

Companion pack includes Cloth Config 21.11.169, EntityCulling 1.12.3, Exordium 2.1.1, Fabric API 0.141.7+1.21.11, FerriteCore 8.2.0, ImmediatelyFast 1.14.4+1.21.11, Krypton 0.2.10, Lithium 0.21.4+mc1.21.11, Mod Menu 17.1.0-beta.2, Sodium Extra 0.9.6+mc1.21.11, Sodium 0.8.15+mc1.21.11.

Expanded test additionally loaded BadOptimizations 3.0.1, Concurrent Chunk Management Engine 0.4.0-alpha.0.28+1.21.11, Debugify 1.21.11+1.2, Dynamic FPS 3.11.6, Entity Texture Features 7.2.11, Fabric Language Kotlin 1.14.4+kotlin.2.5.0, FastQuit 3.1.3+mc1.21.11, Fzzy Config 0.7.7+1.21.11, Iris 1.10.8+mc1.21.11, More Culling 1.6.2, Particle Core 0.3.2+1.21.11, Reese's Sodium Options 2.2.9+mc1.21.11, ScalableLux 0.3.0-alpha.0.3+1.21.11, ThreadTweak 0.1.8+mc1.21.11, YetAnotherConfigLib 3.8.2+1.21.11-fabric.

