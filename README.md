# WeatherHud

A mod that provides a small display of weather counters on the HUD.

## Features

- Shows rain and thunder countdown timers
- Green = active (rain/thunder on), Red = inactive (rain/thunder off)
- Keybind for toggling the display visibility
- Works on both client and server (mod required on both sides)

## Supported Versions

| Minecraft | Mod Version |
|-----------|-------------|
| **26.1.x / 26.2.x** | 1.0.4 (this branch) |
| 1.19.2 | [main branch](https://github.com/RLLD576/WeatherHud/tree/main) |

## Reference

For learning how to interpret the weather counters, please refer to the [Thunderstorm behavior article](https://minecraft.wiki/w/Thunderstorm#Behavior) of the Minecraft Wiki.

## Building

Requires JDK 25. Run `build.bat` or:

```bash
./gradlew build --no-daemon
```
