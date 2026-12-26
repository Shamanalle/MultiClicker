# Changelog

All notable changes to **MultiClicker** will be documented in this file. In Russian: [CHANGELOG.ru.md](CHANGELOG.ru.md).

## [Unreleased]
### Added
- **Hotbar refill now covers the offhand.** A stack in the offhand that is used up (or runs down to **Top up at**)
  is replaced from the inventory, the same as a hotbar stack. Useful where the offhand item has to be used
  first, such as planting a fungus from the offhand before bone meal in the main hand. No new setting:
  it follows **Refill stacks** and **Top up at**.

### Fixed
- **Hotbar refill: "Top up at" never fired.** The module overwrote its memory of a stack every tick before it asked
  whether the stack had shrunk, so a stack that was running down was only ever replaced once it was empty.
  It now remembers that the stack was used, and tops it up when it reaches the set count.

## [2.8.4] - 2026-12-19
### Added
- **Minecraft 26.4 and 26.4.1 support** across Fabric, NeoForge and Forge:
  - Added the `since_26_4` compatibility layer for Minecraft 26.4's `Screen.extractRenderState` / `extractBackground`
    (reading mouse coordinates and partial ticks from `GuiGraphicsExtractor`), `KeyEvent` repeat flag,
    `FormattedText.getString(int)`, protected `AbstractWidget.visible`, `Holder<SoundEvent>` UI sounds, SDL3
    mouse button polling without `MouseHandler.isLeft/Middle/RightPressed`, Fabric `HudElement` and
    `LevelRenderEvents.COLLECT_SUBMITS`, and NeoForge `RegisterHudLayersEvent`.
  - Replaced vanilla `Mth.clamp` calls (removed in 26.4) with a pure-Java `Numbers.clamp` helper compatible
    with Java 17 through Java 25.
  - Updated the 26.x Gradle build to Fabric Loom 1.19.7, shared identical 26.4 – 26.4.1 builds into one variant,
    and expanded the 26.x multi-loader bundle to 26.1 – 26.4.1.

## [2.8.3] - 2026-11-21
### Added
- **Mining setup prompt:** when **Clicker → Targets** is still set to *Entities*, the **Mining** tab now
  shows a one-click **Enable block mining** / **Mining preset** card, and aiming at a block with a pickaxe,
  shovel, hoe, shears or **Auto tool** shows a one-time hint above the hotbar.

### Fixed
- **HUD disappearing with F3+B hitboxes or F3+G chunk borders on Minecraft 1.21.9 – 26.3:** checked the F3
  text overlay state directly (`isF3Visible` / `isOverlayVisible`) instead of
  `DebugScreenOverlay.showDebugScreen()`, which also returns `true` whenever any persistent world debug
  renderer is active.

## [2.8.2] - 2026-11-14
### Added
- **Background blur** setting under **Interface** (off by default): lets players opt in to vanilla menu
  blurring and dimming behind MultiClicker menus instead of seeing an unblurred world view.

### Fixed
- **Menu background blur rendering over MultiClicker UI:** fixed vanilla `Screen.renderBackground`
  running on top of MultiClicker screens on Minecraft 1.20.2 – 1.21.5 (which blurred and darkened the mod's
  own menu panels whenever Minecraft's *Menu Background Blur* was enabled), and suppressed unwanted in-world
  menu blur across all versions unless **Background blur** is enabled, while keeping the HUD editor clear
  and preserving vanilla backgrounds on the title and reconnect screens.
- **Translations in 26.1 – 26.3 Fabric dev runs:** wired `:common`'s output directories onto both `loom.mods`
  and the dev classpath in `fabric/build26.gradle` so Fabric development runs and client game tests load
  localized resources.

## [2.8.1] - 2026-11-14
### Changed
- **Auto walk & safe inventory coordination:** when a module needs a main-inventory swap while **Auto walk** is
  moving, **Auto walk** briefly pauses for two ticks so the click happens while stationary and resumes automatically;
  **Anti-AFK** also skips `JUMP`, `SNEAK` and `STEP` actions while **Auto walk** is running, and **Auto walk** no
  longer releases external sprinting or `Clicker.jump`.
- **Weapon & enchant support:** **Looting swap** and weapon checks now recognize `ItemTags.SPEARS` on
  Minecraft 1.21.11+, account for `Impaling` bonus damage on aquatic mobs, and check `EquipmentSlot.BODY`.

### Fixed
- **Main menu crash in Statistics on Minecraft 26.1 – 26.3:** resolved `Components not bound yet` crash when opening
  the Statistics screen from the main menu with recorded loot or blocks in `stats.json`.
- **Camera snap & stuck mouse buttons:** cleared accumulated mouse deltas when disabling camera lock on
  Minecraft 1.19 – 1.20.4, reset pressed mouse states on focus transitions, added GLFW/SDL key bounds checks,
  supported scancode keybinds in `KeyCapture`, and avoided `StringIndexOutOfBoundsException` on malformed key names.
- **Auto farm harvesting & replanting:** prevented vanilla `continueAttack` from aborting multi-tick bamboo and
  cocoa breaking on tick 1, fixed Sweet Berry Bush harvesting with bone meal in hand or crouching on Minecraft
  1.20.5+, kept pending replants across the item pickup delay, used closest-point AABB reach checks, matched `-1..+2`
  Y range for growing crops, and prevented double-counting tall sugar cane/bamboo/kelp in statistics.
- **Borrowed inventory slot coordination:** prevented **Hotbar refill**, **Inventory cleaner** and **Offhand** from
  overwriting or dropping slots temporarily borrowed by **Auto eat** or **Auto farm**, and flushed deferred returns
  even after the module finishes or stops.
- **Survival & automation edge cases:** **Auto eat** now eats food held in the offhand as well as the hotbar; **Auto
  potion** falls back to splash potions when `splash` is off and no drinkable potion is available; **Offhand** skips
  firework rockets when elytra only has 1 durability remaining and honors `safeInventory` for all non-totem swaps;
  **Target filter** and **Clicker** ignore fake/NPC players not in the live connection list; **Auto fish** clamps
  `protectRod` max to 63, resets the open-water warning on start, and accounts for hook ground hits.
- **Clicker & Looting swap fixes:** preserved active item use during manual `Use` clicks, avoided `Anti-AFK` jump
  resetting, protected stems/tools against held `onlyWhileHeld` attacks, blocked attack hold leaking onto blocks
  after a mob dies, and prevented **Looting swap** during `hurtTime`/shield blocking or on low-durability axes.
- **Hotbar refill & UI polish:** updated consumption tracking on partial drops, picked the largest refill stack,
  clamped durability thresholds per item max damage, removed unintended text drop shadows in Minecraft 26.1+, fixed
  `EditBox` focus/padding clicks across all screens, improved `HudEditScreen` high-DPI arrow nudging, `StatFormat`
  rounding, Floodgate `.PlayerName` (17-char) validation, GCD final rotation steps, thread-safe webhook testing,
  escaped `100%%` across all 13 language files, and updated documentation.

## [2.8.0] - 2026-11-10
### Added
- **Only while key is held** on each clicker channel (attack, use and jump): while the mod is on, the channel
  clicks or holds only as long as you hold its own key or mouse button yourself.
- **Weapon only** in the clicker: creature attacks run only while holding a sword, axe, trident or mace, so
  you do not punch mobs with food, blocks or torches in hand. Block mining still works.
- **Safe inventory mode** in the clicker: inventory transfers wait until you stop moving and take at most one
  click per tick, avoiding strict movement-inventory anti-cheat flags on servers.
- **Tall crops** in auto farm: cuts the second block of grown sugar cane, bamboo and kelp so the root stays
  planted and grows again.
- **Line of sight** and **Only in view** in auto farm: skips crops hidden behind walls or outside your camera
  view.
- **Protect stems** in mining rules (on by default): prevents breaking pumpkin and melon stems with the
  clicker.
- **Ignored players** and **On totem used** in safety: list friends or alts that safety and nearby-player
  notifications ignore (kept outside shared profiles), and optionally stop or disconnect as soon as a Totem of
  Undying pops.
- **Fireworks with elytra** in the offhand module: keeps firework rockets in the offhand while wearing elytra
  (still yielding to an emergency totem).
- **Eat from inventory** in auto eat (on by default): brings food from the main inventory when the hotbar has
  none, putting the displaced item back afterwards if the hotbar was full.
- **Totem used** notification (in-game and Discord webhook) and **Flash taskbar icon** when an alert fires
  while the game window is unfocused.
- **Active-only filter** in the menu header to show only enabled modules, and **Undo** (`↺ Undo` or
  <kbd>Ctrl</kbd>+<kbd>Z</kbd>) after resetting a module or applying a preset.
### Changed
- The **Fishing** preset now turns on **Hotbar refill**, and hotbar refill also replaces nearly broken fishing
  rods in the offhand and coordinates with auto fish so a spare rod is swapped in before auto fish stops.
- Right-clicking anywhere on a setting row resets it to its default value (except hotkey rows, where right-click
  still clears only the key chip itself).
### Fixed
- **Auto farm** now mines multi-tick blocks such as cocoa pods and melons continuously instead of restarting
  block breaking every tick, and replants cocoa beans onto the jungle trunk it grew on rather than farmland
  below.
- **Clicker** in *Click* mode with *Entities and blocks* now mines blocks continuously instead of resetting
  mining progress on every click, and in *Hold* mode lands repeated charged hits on creatures instead of
  stopping after the first swing.
- **Target highlight** no longer highlights creatures when the attack channel is off or when *Weapon only*
  blocks the hit.
- **Auto reconnect** loads the server's profile before arming the reconnect watcher so a disconnect right
  after joining still reconnects, and waits for open screens (such as resource-pack prompts) to close before
  turning the mod back on.
- **Auto respawn** retries the respawn packet periodically if the first attempt is ignored by server lag or a
  plugin.
- **Statistics** no longer count active time or plot empty CPS bars while the singleplayer game is paused or a
  menu is open.
- **Auto potion** and **Anti-AFK** turn the camera in smooth mouse-quantized steps over several ticks instead
  of snapping instantly, and wait one tick after aiming down before throwing a splash potion on 1.19 – 1.20.6.
- **Safety** and **Notifications** ignore fake NPC entities (Citizens/ZNPCs tabless or version-2 UUID bots)
  when checking for nearby players.
- **Looting finishing blow** reads real item attack-damage attributes (including modded weapons) and accounts
  for Protection enchantments on the target's armor.
- **Auto fish** reserves at least 6 durability when *Protect rod* is on (hooking an entity costs 5 durability)
  so a rod can no longer snap on an accidental entity hook.
- Text selection with Shift+Click and double-click in search and number fields works again on Minecraft
  1.21.9 – 26.3, mouse buttons 4+ no longer throw out-of-bounds checks on 26.3, and middle/side clicks no
  longer trigger sidebar tabs or scrollbar jumps in the menu.

## [2.7.1] - 2026-11-10
### Fixed
- On Minecraft 26.3 the menu buttons, switches, sliders and hotkey chips did not respond to left-clicks (or
  reset the setting instead): Minecraft 26.3 moved from GLFW to SDL3, where mouse button numbers start at 1
  instead of 0. Middle and side mouse buttons can also be bound and held as hotkeys on 26.3 again.

## [2.7.0] - 2026-10-17
### Added
- **Auto reconnect** (new *Session* category): after the connection is lost it waits, joins the server again,
  loads the server's profile and turns the mod back on. It can also come back after a kick (for example for
  being idle), but never after a ban, a login from elsewhere, the safety disconnect or leaving by hand. The
  disconnect screen counts down and has a *Reconnect now* button.
- **Discord webhook** in notifications: the mod stopping by itself, a lost connection and the reconnect, a
  death, a player nearby, a full inventory, a reached goal and the session summary can be posted to a Discord
  channel, each switched separately. The URL is entered in a text field with a *Test* button and is never saved
  into profiles.
- **Session goal**: kills, attacks, clicks, catches, fish, treasure, harvest, mined blocks, experience or food
  eaten, with a target number. A progress bar in the HUD, a notification when the goal is reached and, if you
  like, the mod turns off.
- **Auto potion**: drinks or throws potions from the hotbar, healing or regeneration at low health and fire
  resistance when burning or in lava. Splash potions can be preferred; regeneration already active is waited
  out.
- **Auto respawn**: on death the mod stops, the death coordinates are written to the chat (only you see them)
  and the respawn button is pressed a second later. Never in hardcore.
- **Mending rotation** in the offhand module: keeps a damaged Mending item in the offhand and swaps in the next
  one once it is repaired, so the experience of a farm repairs every Mending item in the inventory.
- **Bone meal** in auto farm: while nothing is ripe, growing wheat, carrots, potatoes, beetroots, cocoa and
  sweet berries in range get bone meal from the inventory.
- **Open water check** in auto fish: the HUD shows whether the bobber floats in open water, the only place
  treasure is caught, and a warning comes once per cast when it does not.
- **Overview page**, the first page of the menu: whether the mod is on and for how long, the session's stats,
  the goal's progress, every module as a chip (click to switch it, right-click to open its settings) and the
  hotkey conflicts.
- **HUD editor**: drag the status panel anywhere; it snaps to the edges and the middle of the screen (Shift
  places it freely). The arrow keys nudge it, the mouse wheel scales it, R or a right-click puts it back in the
  corner.
- **Hotkey conflict warnings**: a key that a module, channel or profile shares with another one of them or
  with a game or mod key binding is highlighted, and its tooltip names the others.
- The Fabric jars are listed for Quilt too: they run on Quilt Loader 0.30 and newer with Fabric API. CI starts
  them on Quilt at the oldest and newest version of each jar.
### Changed
- The menu is reworked: module cards fold away, each card has its actions in the header, settings can be
  picked and changed from the keyboard (↑/↓, ←/→, Enter, Backspace), and the tooltip of a setting shows its
  default value. Notifications and the new modules for long sessions are in the *Session* category.
- Auto eat and auto potion share one item-use helper: other modules wait while either of them uses an item.
- After an upload to Modrinth, CI reads the version back and checks its file, loaders and game versions.
### Fixed
- On Forge 1.21.3 and newer the outline and filled target highlight styles are drawn again: a mixin into the
  world renderer replaces the render event Forge no longer has.

## [2.6.1] - 2026-10-12
### Added
- Forge for Minecraft 1.20.2 – 1.20.4, 1.20.6, 1.21 – 1.21.1, 1.21.3 – 1.21.11 and 26.1 – 26.3 (Forge has no
  builds for 1.20.5 and 1.21.2). On Forge 1.21.3 and newer the outline and filled highlight styles are not drawn,
  as Forge has no world rendering event there; the glow style works.
### Changed
- A release now has 6 jars instead of 36: Fabric 1.19 – 1.20.4 and 1.20.5 – 1.21.11, Forge 1.19 – 1.20.1 and
  1.20.2 – 1.21.11, NeoForge 1.20.2 – 1.21.11, and one jar for 26.1 – 26.3 on Fabric, NeoForge and Forge.
  NeoForge for 1.20.1 takes the Forge jar for 1.19 – 1.20.1. Each jar starts the build made for the running
  Minecraft version.
### Fixed
- On Forge 1.19 – 1.20 and on NeoForge for 1.20.1 and 1.20.2 the mod's translations were not loaded: the jar had
  no `pack.mcmeta`, and without it these loaders skip the resources of a mod.

## [2.6.0] - 2026-10-11
### Added
- A hint when the crosshair rests on a player for a second while players are off in the target filter (the
  default): it says once per start where to turn them on, instead of the clicker silently doing nothing.
### Changed
- **Pause while using items** turned off now lowers a raised shield for one tick to land the hit when the weapon
  is charged, and raises it again. While eating, drinking or drawing a bow the attack waits: the game drops
  attacks then anyway.
- Auto farm also replants from seeds in the main inventory: they are swapped into the hand for the planting and
  back again.
### Fixed
- A clicker channel (attack, use or jump) switched off by its hotkey while the mod was on kept its key held,
  and a Looting weapon swap in progress stayed stuck, which also held up auto eat, hotbar refill, auto farm and
  auto tool.
- Auto eat could not finish a meal while the use clicker was on: the clicker let go of the use key on the
  tick the meal started. With the use clicker clicking every tick (and with the default 4 ticks) it never ate.
- Auto eat now eats while the use clicker holds a shield up in hold mode instead of waiting forever.
- The offhand module no longer swaps out the fishing rod auto fish uses from the offhand (only an emergency
  totem still does).
- Mining stopped at a worn tool even with auto tool on and another good tool in the hotbar; auto tool now
  takes the other tool.
- Loading a profile saved by an older version reset nothing it did not mention: settings added since kept
  the values of the previous setup. They now go back to their defaults.
- Clicks the game drops were counted as attacks and used up the click delay: attacks while an item is in use
  (with "Pause while using items" off) and in the half second the game ignores attacks after a swing into the
  air. They inflated the statistics and brought the attack limit closer.
- With "Wait for full charge", a swing into the air ("Targets: anything") no longer comes before the weapon is
  charged (it also uses up the charge), and the click delay counts from the charge as it does for creatures.
- The Looting finishing blow ignored the click interval and the random delay, and the next click came right
  after it. It now keeps the rhythm of the attack channel, and a long interval no longer makes it give up.
- With auto tool, a creature in the crosshair was hit with the pickaxe until the tool switched back after half a
  second; the weapon now comes back first.
- The ender dragon could not be attacked or highlighted: the crosshair finds its body parts, which the target
  filter treated as "other". The dragon now counts as hostile.
- Players in creative mode are no longer attacked: they take no damage, and every hit used up the charge.
- The Looting finishing blow no longer switches weapons against players: Looting does not change what a player
  drops, and the swap took the weapon chosen for the fight out of the hand.
- Hotbar refill no longer brings back items the inventory cleaner throws out of the hotbar.
- Switching "Work in background" while the mod runs takes effect at once instead of at the next start.
- Loading a profile with its hotkey or for a server while the mod runs reset the attack and catch limits, the
  start delay and the counters in the HUD; they now go on.

## [2.5.0] - 2026-10-10
### Changed
- **Fewer files.** Minecraft versions the mod builds into the same code for share one jar: 1.19 – 1.19.2,
  1.20 – 1.20.1, 1.20.2 – 1.20.4, 1.21 – 1.21.1, 1.21.2 – 1.21.4, 1.21.6 – 1.21.8 and 26.1 – 26.1.2 (Fabric;
  Forge 1.19 – 1.19.2; NeoForge the same groups from 1.20.2). The file names the range, for example `MultiClicker-fabric-<mod version>+1.21.6-1.21.8.jar`.
  Before a release, CI builds the mod for every version of the range and checks that the code is the same
  byte for byte.
- The changelog on Modrinth and CurseForge is also given in Russian ([CHANGELOG.ru.md](CHANGELOG.ru.md)).

## [2.4.0] - 2026-10-10
### Added
- **Statistics.** A new screen in the menu (▤ *Statistics*) with what the mod did, kept between games:
  the current session, each server, all time and the last 20 sessions. It counts clicks, attacks, kills
  by mob, damage and DPS, catches by kind (fish, treasure, junk) and item, harvested crops, mined blocks,
  food eaten, totems used, deaths, experience, items dropped by the inventory cleaner, hotbar refills and
  anti-AFK actions, with rates per hour.
- **Graphs.** For the live session: real clicks per second against the target over the last minute, and
  a per-minute chart of clicks, kills, damage, catches, harvest, blocks or experience.
- **Exact damage.** Damage is measured from the health the mobs lose after your hits (on 1.19.4 and
  newer, from the server's damage events). Where a server hides the health of mobs, the screen says the
  damage is unknown instead of guessing.
- **Export and reset.** All statistics can be exported to a CSV file next to `stats.json`; reset asks for
  a second click.
- **Session summary.** When the mod is turned off after more than 30 seconds, a line in the chat sums up
  the session (*Notifications → Session summary*).
- **HUD.** The session lines also show damage, catches, harvest, blocks and experience, and optionally
  the rate per hour (*HUD → Per hour*).

## [2.3.0] - 2026-10-10
### Added
- **NeoForge.** A NeoForge jar for every Minecraft version from 1.20.1 to 26.3. It needs no other mods;
  the settings button is in the mod list. NeoForge does not exist for 1.20, and on 1.20.1 the jar runs on
  NeoForged Forge 47.1. All highlight styles work on NeoForge, including 1.21.9.
- **Minecraft 1.20 to 1.20.6** on Fabric.
- **Minecraft 1.19 to 1.19.4** on Fabric and Forge.
- **Forge.** A Forge jar for Minecraft 1.19 to 1.20.1 (for 1.20.1 it is the same file as the NeoForge
  jar, which runs on Forge 1.20.1 as is). On 1.19 to 1.19.3 the filled highlight is drawn additive (brighter where it
  overlaps), and search fields have no hint text before 1.19.3.
- **Notifications.** A message above the hotbar or in the chat, with a chime, when something needs your
  attention while the mod works: the inventory is full, the tool in hand is about to break, the last item in
  hand is used up or broke, auto eat finds no food, a player comes within a set radius, a fish is caught, or
  the mod stopped by itself and why. Each notification can be turned off; repeats are held back for a while.
- **Anti-AFK: switch slot.** Selects the next hotbar slot for a moment and goes back. Vanilla and most
  servers count it as activity even where they ignore swings and head turns. It waits while the clicker,
  a fishing line, an item in use or another module needs the item in hand. On by default.
- **AFK in place preset.** Only anti-AFK, without walking or jumping: sneak, swing and switch slot.

## [2.2.0] - 2026-10-09
### Added
- **Hotkeys.** Every module, each clicker channel (attack, use, jump) and each saved profile can get its
  own key or side mouse button that switches it while playing. Set them with the ⌨ button on a module card,
  the *Hotkey* row of a channel, or in *Profiles*. Profiles and presets never change hotkeys.
- **Click speed in clicks per second.** Each clicker channel can set its speed as an interval in ticks
  (as before) or as a rate from 1 to 20 CPS. Fractions of a tick carry over, so 12 CPS is kept on average.
- **Choice of random delay.** *Even* (as before), *bell curve* (a steady rhythm around the middle) and
  *natural* (mostly short, sometimes a longer pause). Natural is the new default; settings from earlier
  versions keep the even delay.
- **Sharing profiles.** A profile, or the current settings, can be copied as one line of text and pasted
  by someone else. Shared profiles never bring hotkeys and never overwrite an existing profile.
- **Profiles per server.** A profile can load by itself when you join a given server or single player.
- **Hotbar refill** module: a used-up hotbar stack or a broken tool is replaced by the same item from the
  inventory, a stack can be topped up before it runs out, and the tool in hand is swapped for a spare
  before it breaks (a tool with Mending is kept).
- **Auto farm** module: harvests ripe wheat, carrots, potatoes, beetroots, nether wart, cocoa and sweet
  berries around you (or only under the crosshair) and plants them again.
- **Farming** preset: auto farm, hotbar refill and auto eat.
- The HUD shows the loaded profile.
- Unit tests for the click timing, the random delay, profile sharing and the config files; CI runs them
  with every build.

### Changed
- Menu: click a number to type an exact value; changed settings are marked with a dot; a module can be
  reset at once with ↺; <kbd>Tab</kbd> switches the category; the cards slide in when the category changes;
  tips in the footer take turns.
- Profiles screen: wider, with a hotkey, the server binding and copying for each profile, *Paste* to add
  a shared profile, and *Save* turns into *Overwrite* when the name is taken. The loaded profile is marked.
- Loading a profile or a preset while the mod is on restarts the modules, so none keeps a key pressed.
- The config file has format version 3. Older files are converted when they are loaded; a file from a
  newer version is backed up to `multiclicker.json.v<N>.bak` before it is saved over.

## [2.1.1] - 2026-10-01
### Fixed
- The author in the mod metadata (shown in Mod Menu) is now Shamanalle.

### Changed
- The in-game tests pass on every version from 1.21.4 to 26.3 on the CI runners. On 1.21.9 to 1.21.11 the
  world load used to stall because the blurred menu background took the frame time of the software renderer.

## [2.1.0] - 2026-09-30
### Added
- Support for 17 Minecraft versions: 1.21, 1.21.1 to 1.21.11 and 26.1, 26.1.1, 26.1.2, 26.2, 26.3.
  Every version has its own jar (`MultiClicker-fabric-2.1.0+<minecraft version>.jar`).
- CI builds every version and plays the in-game tests on 1.21.4 and newer. 1.21 to 1.21.3 have no
  client test API in Fabric API, so they get a start-up check (the mod loads and every mixin applies).

### Changed
- One source tree for all versions: version specific code sits in small compat classes that are
  layered per Minecraft version.
- Fabric Loader 0.17 or newer is required from Minecraft 1.21.9 on (Fabric API needs it anyway).

### Known limits
- Minecraft 1.21.9: the outline and filled styles of the target highlight are not drawn (Fabric API
  for this version has no world rendering events). The glow style works. 1.21.10 and newer are fine.

## [2.0.1] - 2026-09-29
Everything below was found and checked by playing the mod in a real game (new in-game tests).

### Fixed
- Looting finishing blow never triggered: the client does not know the held weapon's attack
  damage bonus, so the kill was never predicted. The damage is now computed from its parts.
- Toggle sprint / toggle sneak: auto walk flipped sprint on every tick and anti-AFK left the
  player sneaking. Keys in toggle mode now get back exactly the state they had.
- Auto eat opened the chest, door or villager trade in the crosshair (and fed carrots to pigs):
  food is now eaten directly, without interacting with what you look at.
- Auto eat could send an attack with the food already in hand; modules now take turns with the
  hotbar (auto eat, Looting swap, auto tool) and give a slot back only if you did not pick
  another one meanwhile.
- Offhand took the hotbar food auto eat needed; it no longer swaps behind an open screen
  (except an emergency totem) and keeps the torch while auto tool holds a shovel.
- Auto fish only counts catches that were reeled in and keeps waiting when the fish got away.
- Inventory cleaner no longer drops items while you sort your inventory.

### Added
- 11 more languages: Ukrainian, German, French, Spanish, Portuguese (Brazil), Polish, Italian,
  Turkish, Chinese (Simplified), Japanese and Korean. Enchantments, items and mobs are called
  the way the game calls them in each language. The Mod Menu description is translated too.

### Changed
- Auto fish works with the rod in either hand, whatever the other hand holds.
- A setting name that does not fit is shown in full in its tooltip.
- Menu: the title no longer overlaps the categories; the sidebar fits Russian names and turns into
  icons on small screens; sliders shrink so setting names stay readable; module descriptions wrap
  to two lines; search also finds English names in any language.
- The HUD module list no longer shows the mining rules.
- A one-time chat hint shows the menu and toggle keys the first time you join a world.

## [2.0.0] - 2026-09-25
Full rewrite of the mod.

### Changed
- New architecture: modules with typed, translatable settings and a single versioned config file
  (`config/multiclicker.json`, written atomically). Old `multiclicker-settings.json` is not migrated.
- Clicks go through vanilla key mappings: the attack cooldown, block breaking and server sync are
  exactly vanilla, and keys the player physically holds are never released by the mod.
- Settings are loaded when the game starts instead of on the first server join.
- Completely redesigned settings menu: category sidebar, module cards, instant search, tooltips,
  animated controls, right-click reset, list editor with item icons, profiles and presets screen.
- Redesigned HUD panel.
- Full English and Russian localization (the Spanish file was incomplete and has been removed).

### Added
- Mining with a held attack key keeps working when the game window is in the background.
- "Work in background" option: the game does not pause on focus loss while the mod is active.
- Target filter: ignore named mobs, pets and invisible entities; armor stands and other non-mob
  entities are skipped unless enabled.
- Auto fish: auto cast, recast timeout, rod protection, catch limit.
- Auto tool prefers tools that actually drop the block; tool durability protection.
- Safety module: stop or disconnect on low health, damage or a nearby player.
- Session time limit; profiles and built-in presets (mob farm, mining, fishing).
- Looting finishing blow: predicts whether the next hit kills the target (attack attribute,
  Strength/Weakness, Sharpness/Smite/Bane, target armor, toughness, Resistance, absorption),
  selects the best Looting weapon from the hotbar, waits until it is charged, hits and switches back.
- Camera lock: mouse movement does not turn the camera while the mod is active.
- Offhand module (replaces auto totem): totem > food > torch with a pickaxe > shield, with
  hysteresis, no swaps while an item is in use (except an emergency totem), never takes the held item.

### Removed
- Settings that had no real effect: "GCD patch", polling rate, skip chance.
- Direct packet attacks and attacking entities that already left the crosshair.
- Anti-AFK chat spam, the unused NeoForge module and generated analysis files.

## [1.0.0] - 2026-09-25
### Architecture & Refactoring
- Completely modernized modular architecture on top of Architectury Loom (Fabric & NeoForge targets).
- Removed legacy development artifacts, debug dumps, and stub mixins.
- Migrated profile storage to standard `config/multiclicker-profiles/` with centralized SLF4J/Log4j2 logging.
- Upgraded 3D ESP rendering pipeline to native `RenderType.lines()` and `RenderType.debugQuads()` compatible with Minecraft 1.21.8+.

### Features
- **Combat Clicker**: Independent LMB, RMB, and Jump control with separate Click/Hold modes, speeds, and randomization ranges.
- **Smart Combat & Anti-Cheat**: 1.9+ cooldown-aware attacks, automatic critical hit timing, weapon checking, normal/Gaussian click distribution, miss penalties, jitter simulation, and network lag protection.
- **Survival & Automation**: Auto-Totem, Smart Offhand, Panic Mode, Auto-Eat, Auto-Tool, Mining Block Filters, Auto-Fish, Anti-AFK, Auto-Walk, and Trash Drop.
- **Visuals & HUD**: Real-time HUD (CPS, DPS, KPM, Ping, TPS, Active Modules) with 4-corner positioning and 3D ESP with 8 rendering modes (Box, Filled, Circle, Arrow, Beacon, Glow, Cylinder, Cone) in 10 customizable colors.
- **UI & Configuration**: Modern sidebar navigation interface (v7) with smooth transitions, live search, profiles export/import, and toast notifications.
