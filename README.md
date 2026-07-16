# Combat Disabled Items - Fabric 1.21.11

A [Fabric](https://fabricmc.net/) mod reimplementation of
[Combat Disabled Items](https://github.com/sacdj1/combat-disabled-items),
targeting **Minecraft 1.21.11**. Get hit by another player and configured
items become unusable for a set duration.

This is one of several parallel builds of the same core concept - see the
[datapack](https://github.com/sacdj1/combat-disabled-items) for the most
complete, mature version, or the sibling mod/plugin repos for other
platforms/versions.

Fabric on Minecraft "26.2"/"26.1.2" isn't buildable yet - Fabric's own
mapping pipeline (intermediary) hasn't caught up to the 26.x version line
as of this mod's creation, so 1.21.11 is the newest fully-supported target
for now.

## Status

Early scaffold. Working: PvP hit detection tags both players, firework
rocket use is blocked while tagged, a basic "In Combat!" message shows.
Not yet ported: item disguise/restore (vanishing instead of a real
type-swap), configurable duration/settings, wind charge/elytra locking,
GUI config, one-shot detection, test dummies.

## Build

Requires JDK 21.
```
./gradlew build
```
Jar lands in `build/libs/`.

## Run in a dev environment

```
./gradlew runClient
./gradlew runServer
```

## License

Free for personal and non-commercial use under
[CC BY-NC-SA 4.0](LICENSE.md). Commercial use needs a separate license -
same terms as the [datapack](https://github.com/sacdj1/combat-disabled-items#commercial-licensing).
