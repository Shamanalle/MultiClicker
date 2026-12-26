<div align="center">

<img src="docs/images/en/banner.png" width="800" alt="MultiClicker: an auto clicker and AFK helper">

[![Minecraft 1.19 – 26.4.1](https://img.shields.io/badge/Minecraft-1.19%20%E2%80%93%2026.4.1-62b47a)](https://minecraft.net/)
[![Fabric](https://img.shields.io/badge/loader-Fabric-dbd0b4)](https://fabricmc.net/)
[![Quilt](https://img.shields.io/badge/loader-Quilt-8e4dd0)](https://quiltmc.org/)
[![NeoForge](https://img.shields.io/badge/loader-NeoForge-e68c37)](https://neoforged.net/)
[![Forge](https://img.shields.io/badge/loader-Forge-2b2b33)](https://files.minecraftforge.net/)
[![Release](https://img.shields.io/github/v/release/Shamanalle/MultiClicker?color=4c8bf5)](https://github.com/Shamanalle/MultiClicker/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/Shamanalle/MultiClicker/total?color=e8466a)](https://github.com/Shamanalle/MultiClicker/releases)
[![In-game tests](https://github.com/Shamanalle/MultiClicker/actions/workflows/gametest.yml/badge.svg)](https://github.com/Shamanalle/MultiClicker/actions/workflows/gametest.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-lightgrey)](LICENSE)

**English** · [Русский](README.ru.md)

![A mob farm with MultiClicker: the status panel and the highlighted target](docs/images/en/hud.png)

</div>

Auto clicker mod for Minecraft 1.19 – 26.4.1 (Fabric, NeoForge and Forge). Clicks the attack, use and jump keys at a rhythm you set.
Includes modules for AFK farming, mining, crop farming and fishing: auto eat, auto fish, auto farm,
auto tool, hotbar refill, offhand, safety stop, anti-AFK and others. Every module, clicker channel and
profile can have its own hotkey.

## Quick start

1. Install [Fabric Loader](https://fabricmc.net/use/), [NeoForge](https://neoforged.net/) or
   [Forge](https://files.minecraftforge.net/) for your Minecraft version. Supported: 1.19 – 1.19.4,
   1.20 – 1.20.6, 1.21 – 1.21.11 and 26.1 – 26.4.1
   (see [versions](#supported-versions)).
2. Put the jar for your loader and version range from the
   [latest release](https://github.com/Shamanalle/MultiClicker/releases/latest) into the `mods` folder:
   - Fabric: `MultiClicker-fabric-<mod version>+1.19-1.20.4.jar` or `+1.20.5-1.21.11.jar` together with
     [Fabric API](https://modrinth.com/mod/fabric-api). Optional: [Mod Menu](https://modrinth.com/mod/modmenu)
     adds a settings button to the mod list.
   - Quilt: the same Fabric jar, with Quilt Loader 0.30 or newer and Fabric API.
   - NeoForge: `MultiClicker-neoforge-<mod version>+1.20.2-1.21.11.jar` (for 1.20.1 the Forge jar
     `+1.19-1.20.1`), nothing else is needed. The settings button is in the mod list.
   - Forge: `MultiClicker-forge-<mod version>+1.19-1.20.1.jar` or `+1.20.2-1.21.11.jar`, nothing else is
     needed.
   - 26.1 – 26.4.1 on any of the three loaders: `MultiClicker-<mod version>+26.1-26.4.1.jar` (on Fabric together
     with Fabric API).
3. Join a world and press <kbd>O</kbd> to open the menu, <kbd>I</kbd> to turn the mod on or off.

Pick a ready-made setup under **Profiles → Presets**, then press <kbd>I</kbd>:

| Preset | What it sets up |
|:--|:--|
| **Mob farm** | Attacks on full charge with a small random delay. Passive mobs, pets and named mobs are left alone. Auto eat and anti-AFK are on. |
| **Mining** | The attack key is held, blocks are broken, auto tool picks the pickaxe, the clicker stops when the inventory is full. Auto eat is on. |
| **Fishing** | The clicker is off, auto fish reels in and casts again, hotbar refill swaps in spare rods. Auto eat and anti-AFK are on. |
| **Farming** | The clicker is off, auto farm harvests ripe crops around you and plants them again, hotbar refill brings more seeds. Auto eat is on. |
| **AFK in place** | The clicker is off. Anti-AFK only sneaks, swings and switches the hotbar slot, so you never leave the spot. |

Your own settings can be saved as profiles: load one with a hotkey, have it load by itself on a server,
or share it with others as a line of text.

> Many multiplayer servers don't allow auto clickers. Check the rules before using the mod online.

## Features

Every option has a tooltip in the menu. Right-click a setting to reset it.

### Auto clicker
- **Three channels: attack (LMB), use (RMB) and jump.** Each one can *click* or *hold* the key (always or
  *only while you hold it yourself*) and has its own speed, hold time, pause, random delay and hotkey.
- **Speed in ticks or in clicks per second.** Set an interval in ticks, or a rate such as 12 CPS: the
  fractions of a tick carry over, so the rate is kept on average.
- **Random delay of your choice.** *Even* (any value up to the maximum), *bell curve* (a steady rhythm
  around the middle) or *natural* (mostly short, now and then a longer pause, like a person).
- **Wait for full charge.** Attacks only when the weapon is charged, for full damage. Turn it off for
  1.8-style PvP.
- **Targets and Weapon only.** Only allowed creatures, creatures and blocks (mining), or anything, even into
  the air. *Weapon only* limits creature hits to swords, axes, tridents and maces while still allowing mining.
- **Pause while using items.** No attacks while you eat, drink, block or draw a bow. Turned off, a raised shield is
  lowered for a moment to land the hit.
- **Looting finishing blow.** Predicts whether the next hit kills a mob. If so, it switches to the hotbar
  weapon with the best Looting, waits for it to charge, hits and switches back.
- **Safe inventory mode.** Waits until you stand still and performs at most one inventory click per tick for
  strict multiplayer servers.
- **Start delay**, **attack limit** and **time limit**: the mod turns itself off when they run out.
- **Work in background.** The game keeps running when its window loses focus.
- **Lock camera.** Mouse movement doesn't turn the camera while the mod is on.
- Keys you hold yourself are not released. The clicker pauses while a screen is open.

### Target filter
Players, hostile, neutral and passive mobs and other entities (boats, minecarts, armor stands, end
crystals) are switched separately. On top of that: ignore babies, named mobs, pets and invisible
mobs. Players in creative mode are never attacked: they take no damage. Players are off by default; when
the crosshair rests on one, a notification says once where to turn them on.

### Survival
- **Safety.** Stops the mod, or leaves the server, when your health drops to a threshold, when you
  take any damage, when a Totem of Undying pops, or when another real player comes within a set distance
  (with an *Ignored players* list for friends and alts).
- **Offhand.** Keeps one item in the offhand, by priority: a totem at low health, food when you're hungry,
  firework rockets while wearing elytra, a torch while you hold a pickaxe, Mending items, otherwise a shield.
  It can also rotate Mending items: a damaged one stays in the offhand until it is repaired, then the next
  takes its place, so the experience of a farm repairs them all.
- **Auto eat.** Eats the best safe food from the hotbar (and brings food from the main inventory when the
  hotbar has none), then returns to the previous slot. It can skip harmful food (rotten flesh, pufferfish,
  suspicious stew…) and golden food. It never opens the chest, door or villager you look at.
- **Auto potion.** Drinks or throws potions from the hotbar: healing or regeneration at low health, fire
  resistance when you burn or stand in lava. Splash potions can come first.
- **Auto respawn.** On death stops the mod, writes the death coordinates to the chat and respawns a second
  later (never in hardcore).

### Automation
- **Auto fish.** Reels in on a bite after a reaction time you set, casts again, recasts if nothing
  bites for too long, stops when the rod is about to break (unless hotbar refill has a spare ready) or
  after a number of catches. The rod can be in either hand. The HUD shows whether the bobber is in open
  water, the only place treasure is caught.
- **Anti-AFK.** Jump, sneak, swing, look around, step or switch the hotbar slot for a moment, at random
  intervals between a minimum and a maximum. Each action can be turned off. Sneak, swing and the slot
  switch keep you on the spot; the slot switch also counts on servers that ignore swings and head turns.
- **Auto walk.** Walks forward, optionally sprinting and jumping over obstacles.
- **Auto farm.** Harvests ripe wheat, carrots, potatoes, beetroots, nether wart, cocoa and sweet berries
  around you (or only under the crosshair, within line of sight, or inside your field of view), cuts the
  second block of tall sugar cane, bamboo and kelp, and replants crops from the offhand, the hotbar or the
  inventory. While nothing is ripe it can use bone meal on the growing crops.
- **Hotbar refill.** When the last item of a hotbar stack (or of the offhand stack) is used up, or a
  tool breaks, the same item comes in from the inventory; a stack can also be topped up before it runs
  out. The tool or weapon in your hand (and a fishing rod in the offhand) is swapped for a spare before
  it breaks, so a tool with Mending is kept.
- **Inventory cleaner.** Throws out the items from your junk list, one stack at a time. It never
  touches the hotbar unless you allow it.

### Mining
- **Mining rules.** A whitelist or blacklist of blocks the clicker may break, edited in a list editor
  with item icons. It protects pumpkin and melon stems by default, can stop when the inventory is full,
  and protects the held tool from breaking.
- **Auto tool.** Picks the fastest hotbar tool for the block, taking Efficiency into account, skips
  nearly broken tools and switches back afterwards.

### Session
- **Auto reconnect.** When the connection is lost, waits, joins the server again, loads its profile and
  turns the mod back on. It can come back after a kick for being idle too, but never after a ban, a login
  from elsewhere, the safety disconnect or leaving by hand.
- **Session goal.** Kills, catches, harvest, mined blocks, experience and more, up to a number you set: a
  progress bar in the HUD, a notification when it is reached, and the mod can turn itself off.
- **Notifications.** A message above the hotbar or in the chat, with a chime (and an optional taskbar flash
  when the window is unfocused), when something needs your attention while the mod works: the inventory is
  full, the tool in hand is about to break, the last item in hand is used up, auto eat finds no food, a
  totem pops, a player comes near, a fish is caught, or the mod stopped by itself and why. Each one can be
  turned off. The important ones can also go to a **Discord webhook**, so you know what happens while you
  are away.

### Interface
- **Overview.** The first page of the menu: whether the mod is on, the session, the goal, every module as a
  chip (click to switch it, right-click for its settings) and the hotkey conflicts.
- **HUD.** A status panel with the scale you choose: the loaded profile, active channels, clicks per
  second, attacks, kills, damage, catches, harvest, session time (with rates per hour if you like), the
  goal, ping, server TPS, FPS and the list of active modules. Every line can be hidden. Put it in a
  corner, or drag it anywhere in the HUD editor: it snaps to the edges and the middle of the screen.
- **Target highlight.** The creature about to be hit is outlined, filled or glowing, in a color you
  pick.
- **Menu.** Categories, an *Active only* filter, module cards that fold away, search (also by English
  names), tooltips with the default value and a list editor with item icons. Click a number to type an
  exact value; changed settings are marked with a dot, a whole module can be reset with ↺, and resetting a
  module or applying a preset can be undone (`↺ Undo` or <kbd>Ctrl</kbd>+<kbd>Z</kbd>). Every setting can
  be reached from the keyboard. Fits the window size; on small screens the sidebar turns into icons.
- **Feedback.** Accent color, optional menu background blur, and a sound and message above the hotbar when the mod turns on or off.
- **Statistics.** What the mod did, kept between games: for the session, for each server and for all
  time, plus the last 20 sessions. Clicks, kills by mob, damage and DPS, catches by kind and item, harvest,
  mined blocks, food, totems, deaths, experience and more, with rates per hour. The live session shows
  the real clicks per second against the target over the last minute and a chart per minute. Damage is
  measured from the health of the mobs, so it is exact; where a server hides their health it says so
  instead of guessing. Export to CSV, reset with a second click, and a summary in the chat when you stop.
- **Hotkeys.** Any module, each clicker channel and each profile can get a key (or a side mouse button)
  that switches it while you play. Hotkeys stay as they are when you load a profile or a preset. A key
  that is also bound to something else is highlighted.
- **Profiles.** Save your settings under a name and load them later, with a hotkey or by themselves when
  you join a given server or single player. Copy a profile as a line of text to share it, and paste one
  you got from someone else.

## Screenshots

| | |
|:--:|:--:|
| ![Clicker settings](docs/images/en/menu_clicker.png) | ![Automation modules](docs/images/en/menu_automation.png) |
| Settings: every module is a card, with a tooltip for every option | Automation: auto farm with a hotkey, auto fish |
| ![Survival modules](docs/images/en/menu_survival.png) | ![Visuals](docs/images/en/menu_visual.png) |
| Survival: safety, offhand and auto eat | Visuals: HUD and target highlight |
| ![Presets and profiles](docs/images/en/profiles.png) | ![Block list editor](docs/images/en/list_editor.png) |
| Presets and your own profiles, with a hotkey, a server and sharing | List editor: item icons, add the held item or the block you look at |
| ![Overview](docs/images/en/menu_overview.png) | ![Session](docs/images/en/menu_session.png) |
| Overview: status, the current session and its goal at a glance | Session: notifications when something needs your attention |
| ![HUD editor](docs/images/en/hud_editor.png) | ![Statistics](docs/images/en/stats.png) |
| HUD editor: drag the panel, snap it to the edges, scale it with the wheel | Statistics: the session, each server and all time, with graphs and rates per hour |

## Supported versions

Six jars cover every version: two for Fabric (1.19 – 1.20.4 and 1.20.5 – 1.21.11), two for Forge
(1.19 – 1.20.1 and 1.20.2 – 1.21.11), one for NeoForge (1.20.2 – 1.21.11) and one for 26.1 – 26.4.1 on all three
loaders. Inside, each jar carries the build for every version of its range and starts the one made for the
running game:

| Minecraft | Fabric | NeoForge | Forge |
|:--|:--:|:--:|:--:|
| 1.19 – 1.19.4 | ✓ | — | ✓ |
| 1.20 | ✓ | — (NeoForge starts at 1.20.1) | ✓ |
| 1.20.1 | ✓ | ✓ (NeoForged Forge 47.1) | ✓ |
| 1.20.2 – 1.20.4 | ✓ | ✓ | ✓ |
| 1.20.5 | ✓ | ✓ | — (no Forge for 1.20.5) |
| 1.20.6 | ✓ | ✓ | ✓ |
| 1.21 – 1.21.1 | ✓ | ✓ | ✓ |
| 1.21.2 | ✓ | ✓ | — (no Forge for 1.21.2) |
| 1.21.3 – 1.21.11 | ✓ | ✓ | ✓ |
| 26.1 – 26.4.1 | ✓ | ✓ | ✓ |

Minecraft 1.21.9 and newer needs Fabric Loader 0.17 or newer (0.20 or newer for 26.4+). The Fabric jars also run on
[Quilt](https://quiltmc.org/) Loader 0.30 or newer, together with Fabric API. NeoForge for 1.20.1 is the
NeoForged fork of Forge 47 (still with the Forge API), so it takes the Forge jar for 1.19 – 1.20.1.

- Fabric 1.21.4 and newer: every build plays the in-game tests.
- Fabric 1.19 – 1.21.3 and every NeoForge version: CI checks that the game starts with the mod and that every
  mixin applies.
- Forge: CI starts the release jar in the real game and checks the same.
- The six bundled jars are built on every pull request and started in the real game on every loader and
  version they are published for; on Quilt, the Fabric jars are started on the oldest and newest version of
  their range.
- Fabric 1.21.9: the outline and filled highlight styles are not drawn (Fabric API for this version has
  no world rendering events); the glow style works. On every other version and loader all styles work.
- Before 1.19.3 search fields have no grey hint text.

## Controls

| Key | Action |
|:--:|:--|
| <kbd>I</kbd> | Turn the mod on / off |
| <kbd>O</kbd> | Open the settings |

Rebind them under *Options → Controls → Key Binds → MultiClicker*. Hotkeys for modules and channels are
set in the menu with the ⌨ button of a module card or the *Hotkey* row of a channel; hotkeys for profiles
are set in *Profiles*. Hotkeys do nothing while a menu or the chat is open.

In the menu, start typing to search, press <kbd>Tab</kbd> for the next category, use the mouse wheel or
the arrow keys to fine-tune sliders, or click a number to type it. Without the mouse: <kbd>↑</kbd> /
<kbd>↓</kbd> pick a setting, <kbd>←</kbd> / <kbd>→</kbd> change it, <kbd>Enter</kbd> types a number or
switches a toggle and <kbd>Backspace</kbd> resets it to the default.

## Languages

English, Русский, Українська, Deutsch, Français, Español, Português (Brasil), Polski, Italiano,
Türkçe, 简体中文, 日本語, 한국어. Items, enchantments and mobs use the game's own names in each
language.

## Configuration

Settings are saved in `config/multiclicker.json` and profiles in `config/multiclicker/profiles/`.
The hotkeys and servers of the profiles are kept in `multiclicker.json`, so a shared profile never
brings someone else's keys. Settings from older versions are converted when they are loaded; a file
from a newer version is copied to `multiclicker.json.v<N>.bak` before this version saves over it.
Statistics are kept in `config/multiclicker/stats.json`, and CSV exports are saved next to it.

## Building

You need JDK 21 (JDK 25 and Gradle 9 for Minecraft 26.1 and newer). The version is picked with
`-Pminecraft_version=<version>`; each one is described in `versions/<version>.properties`.

```bash
./gradlew build                       # → fabric/, neoforge/ and forge/build/libs, runs the unit tests
./gradlew :common:test                # unit tests only: click timing, profiles, config files
./gradlew :fabric:runClientGameTest   # starts the game and plays every scenario
```

- `common/` holds the mod itself: modules, settings, the menu and the config.
- `fabric/`, `neoforge/` and `forge/` hold the entry points of the loaders; each is built for the versions
  whose properties name its loader (`neoforge_version`, `forge_version`).
- `common/src/test/` holds the unit tests, which need no running game.
- `fabric/src/gametest/` holds the in-game tests, which are not part of the release jar.

## License

[MIT](LICENSE).
