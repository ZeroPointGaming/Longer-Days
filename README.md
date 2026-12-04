# Longer Days

**More sunlight, shorter nights.** Longer Days stretches daytime to **40 minutes** and keeps night at **10 minutes**, so you get more time to build, explore and farm before the mobs come out.

| | Vanilla | Longer Days |
|---|---|---|
| Daytime | 10 minutes | **40 minutes** |
| Night | 10 minutes | **10 minutes** |
| Full day cycle | 20 minutes | **50 minutes** |

## Features

- **40-minute days, 10-minute nights.** The sun moves at a quarter of its usual speed during the day and at normal speed at night.
- **Smooth sky.** The sun and moon glide across the sky with no jumps or stutter.
- **Server-side.** On multiplayer servers, only the server needs the mod. Players can join with an unmodded client.
- **Lightweight.** One small change to the game's clock: no config files, no extra blocks or items, no performance cost.
- **Works with vanilla commands.** `/time set`, sleeping through the night and the `advance_time` game rule all behave as normal.
- **No Fabric API needed.**

## Requirements

- Minecraft **26.3** (Longer Days 1.1.0). For Minecraft 26.2, use Longer Days 1.0.0.
- Fabric Loader **0.20.1** or newer
- Java 25 (included with the Minecraft launcher)

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for your Minecraft version.
2. Drop the matching jar (`longer-days-1.1.0.jar` for 26.3, `longer-days-1.0.0.jar` for 26.2) into your `mods` folder.
3. Launch the game. That's it.

For servers, put the jar in the server's `mods` folder.

## Known Issues

- **The first-night advancement can trigger during the day.** It may appear while the sun is still up. This only affects when the advancement shows up; gameplay is not affected. A fix is planned for a future update.

## Good to Know

- Only the Overworld's day cycle changes. The End is untouched.
- The world saves the clock's speed. If you uninstall the mod during the day, daytime keeps running slowly. Remove the mod at night, or run `/time rate 1` afterwards, to return to normal.

## Changelog

### 1.1.0
- Updated for Minecraft 26.3. No gameplay changes.

### 1.0.0
- Initial release: 40-minute days and 10-minute nights for Minecraft 26.2.

---

Made by **Zero Development Solutions**. Found a bug or have a suggestion? Leave a comment below!
