# MultiClicker: texts for Modrinth and CurseForge

Everything below is ready to paste. Check the category names in the upload form: both sites rename them
from time to time.

Contents: 1. Project settings · 2. English description · 3. Russian description · 4. Short texts for
the version fields · 5. Upload checklist

---

## 1. Project settings

| Field | Value |
|:--|:--|
| Name | `MultiClicker – Auto Clicker` |
| Slug / URL | `multiclicker` (if it is taken: `multiclicker-fabric`) |
| Summary (Modrinth, 256 characters max; CurseForge, 250 max) | see below |
| Loaders | Fabric, Quilt, NeoForge, Forge |
| Environment | Client: required. Server: unsupported (the mod is client-only) |
| License | MIT |
| Source code | https://github.com/Shamanalle/MultiClicker |
| Issues | https://github.com/Shamanalle/MultiClicker/issues |
| Dependencies | Fabric and Quilt: Fabric API required, Mod Menu optional. NeoForge and Forge: none |
| Modrinth categories (up to 3 featured) | Utility, Game Mechanics, Mobs |
| Modrinth additional categories | Food, Equipment |
| CurseForge categories | Utility & QoL (main; if the list has no such entry: Miscellaneous), plus Food and Armor, Tools, and Weapons |

**Summary, English** (209 characters):

> Auto clicker (autoclicker) and AFK helper for Fabric, NeoForge and Forge: auto attack, auto eat, auto fish, auto farm, auto tool, hotbar refill, anti-AFK and hotkeys for mob farms, mining, farming and fishing.

**Summary, Russian** (for the Russian description or a translation of the project):

> Автокликер для Fabric, NeoForge и Forge с авто-едой, авто-рыбалкой, автофермой, авто-инструментом, пополнением хотбара, второй рукой, аварийной остановкой, анти-АФК и горячими клавишами.

Why this wording: both sites search the name and the summary (Modrinth has no free-form tags, CurseForge has only fixed categories). The words people type
(`auto clicker`, `autoclicker`, `auto eat`, `auto fish`, `auto farm`, `afk`) are in the summary and the first
paragraph. The name weighs most, and the mods on top for `auto clicker` all carry it there, hence
`MultiClicker – Auto Clicker` (a plain description, no loaders or versions, which both sites forbid in the
name). Modrinth shows at most 3 featured categories but filters by the additional ones too; Mobs (mob
farms), Food (auto eat) and Equipment (auto tool, offhand) put the mod in the lists of people browsing those
filters.

---

## 2. English description

Markdown, for Modrinth. CurseForge gets a styled HTML version of both languages instead,
[`curseforge.html`](curseforge.html): colored headings, ✦ feature lines and a screenshot grid. In the
CurseForge description editor switch to the HTML source view (the `<>` button), paste the whole file and
save. Upload the screenshots to the gallery on both sites; the links below point to the
repository images, so they work on Modrinth as they are.

````markdown
![MultiClicker: an auto clicker and AFK helper](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/banner.png)

An auto clicker and AFK helper for Minecraft: it clicks attack, use and jump at the rhythm you set, and its modules take care of AFK farms, mining, crop farming and fishing. Client-side only, works in singleplayer and on servers.

![A mob farm: the status panel and the highlighted target](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/hud.png)

![Quick start](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/header_quick_start.png)

1. Put the jar for your loader and Minecraft version into `mods` (on Fabric also [Fabric API](https://modrinth.com/mod/fabric-api)).
2. In a world press **O** for the menu and **I** to turn the mod on or off.
3. Open **Profiles → Presets**, pick a setup and press **I**.

| Preset | What it does |
|---|---|
| ⚔️ **Mob farm** | Hits on full charge with a small random delay, leaves passive mobs, pets and named mobs alone. Auto eat and anti-AFK on. |
| ⛏️ **Mining** | Holds the attack key, auto tool picks the pickaxe, stops when the inventory is full. |
| 🎣 **Fishing** | Auto fish reels in and casts again, hotbar refill swaps in spare rods. Auto eat and anti-AFK on. |
| 🌾 **Farming** | Auto farm harvests ripe crops around you and plants them again, hotbar refill brings more seeds. |

![Features](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/header_features.png)

**🖱️ Auto clicker**
- Three channels: attack, use and jump. Each one clicks or holds its key (always or only while you hold it yourself), with its own speed, pause, random delay and hotkey.
- Speed in ticks or in clicks per second. Random delay: even, bell curve or natural.
- Waits for full weapon charge (turn it off for 1.8-style PvP), optional *Weapon only* filter, and pauses while you eat, block or draw a bow.
- Looting finishing blow: the killing hit is dealt with the best Looting weapon from the hotbar.
- Safe inventory mode for strict servers, start delay, attack and time limits. Works in the background when the game window is not focused.

**🎯 Targets**
- Players, hostile, neutral and passive mobs and other entities are switched separately.
- Ignore babies, named mobs, pets and invisible mobs. For mining, blocks can be targets too.

**❤️ Survival**
- Safety: stop the mod or leave the server at low health, on any damage, on a totem pop, or when a real player comes near (with an ignored-players list for friends).
- Offhand: a totem at low health, food when you're hungry, fireworks while wearing elytra, a torch with a pickaxe, damaged Mending items, otherwise a shield.
- Auto eat: the best safe food from the hotbar or inventory. It never opens the chest, door or villager you look at.
- Auto potion: healing or regeneration at low health, fire resistance in fire or lava; drinks or throws.
- Auto respawn with the death coordinates in the chat. Mending rotation: damaged Mending items take turns in the offhand.

**⚙️ Automation**
- Auto fish: reels in on a bite after the reaction time you set and casts again. Stops before the rod breaks (or lets hotbar refill swap in a spare). Shows whether the bobber is in open water, where treasure is caught.
- Auto farm: wheat, carrots, potatoes, beetroots, nether wart, cocoa and sweet berries harvested and planted again, tall sugar cane, bamboo and kelp trimmed above the root, plus bone meal while nothing is ripe.
- Hotbar refill: used-up stacks and broken tools are replaced from the inventory. Held tools and offhand rods are swapped out before they break, so Mending tools are kept.
- Anti-AFK (jump, sneak, swing, look around, step), auto walk and an inventory cleaner for your junk list.

**⛏️ Mining**
- A whitelist or blacklist of blocks the clicker may break, edited with item icons, with pumpkin and melon stem protection on by default.
- Auto tool picks the fastest tool for the block, counts Efficiency and skips nearly broken tools.
- Stops when the inventory is full and protects the tool in hand.

**🌙 Session**
- Auto reconnect: joins the server again after a lost connection, loads its profile and turns the mod back on.
- Session goal: kills, catches, harvest, blocks, experience… up to a number, with a progress bar; the mod can stop when it is reached.
- Notifications with a chime (and optional taskbar flash): full inventory, tool about to break, no food, totem pop, a player nearby, a fish caught. The important ones can also go to a Discord webhook.

**👀 HUD and menu**
- Overview page: the state of the mod, the session, the goal and every module at a glance.
- Status panel: profile, CPS, attacks, kills, damage, catches, harvest, session time, goal, ping, TPS, FPS and active modules. Drag it anywhere in the HUD editor, any scale.
- Statistics for the session, each server and all time: kills by mob, exact damage and DPS, catches by kind, harvest, blocks, rates per hour, a live CPS graph, history of the last 20 sessions and CSV export.
- The target about to be hit is outlined, filled or glowing, in your color.
- A menu with search, an active-only filter, foldable cards, undo (`Ctrl+Z`) for resets and presets, tooltips with the default value, exact values and full keyboard control. Hotkey conflicts are pointed out. It fits any window size.

**🔗 Also:** a hotkey for any module, channel or profile (side mouse buttons too), profiles that load by themselves on a given server, a profile shared as one line of text. 13 languages.

![Screenshots](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/header_screenshots.png)

| ![Overview](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/menu_overview.png) | ![Clicker settings](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/menu_clicker.png) |
|:-:|:-:|
| Overview: the mod, the session and its goal at a glance | Every module is a card, every option has a tooltip |
| ![Statistics](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/stats.png) | ![HUD editor](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/hud_editor.png) |
| Statistics with graphs and rates per hour | Drag and scale the status panel |

More in the gallery.

![Downloads: which file do I need?](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/header_downloads.png)

| You play on | File |
|---|---|
| Fabric or Quilt 1.19 – 1.20.4 | `MultiClicker-fabric-…+1.19-1.20.4`, needs [Fabric API](https://modrinth.com/mod/fabric-api) |
| Fabric or Quilt 1.20.5 – 1.21.11 | `MultiClicker-fabric-…+1.20.5-1.21.11`, needs [Fabric API](https://modrinth.com/mod/fabric-api) |
| NeoForge 1.20.2 – 1.21.11 | `MultiClicker-neoforge-…+1.20.2-1.21.11` |
| Forge 1.19 – 1.20.1, NeoForge 1.20.1 | `MultiClicker-forge-…+1.19-1.20.1` |
| Forge 1.20.2 – 1.21.11 | `MultiClicker-forge-…+1.20.2-1.21.11` |
| 26.1 – 26.4.1 on Fabric, Quilt, NeoForge or Forge | `MultiClicker-…+26.1-26.4.1` (on Fabric and Quilt with [Fabric API](https://modrinth.com/mod/fabric-api)) |

[Mod Menu](https://modrinth.com/mod/modmenu) is optional on Fabric and Quilt. Fabric 1.21.9 and newer needs Fabric Loader 0.17 or newer (0.20+ for 26.4+); Quilt needs Quilt Loader 0.30 or newer. On Fabric 1.21.9 only the glow highlight is drawn.

![FAQ](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/en/header_faq.png)

**Does the server need it?** No. It is client-side: put it only into your own `mods` folder. It works in singleplayer and on any server.

**Can I switch to another window while it runs?** Yes. Turn on **Work in background** in the clicker settings and the game keeps running when its window loses focus.

**How do I change the I and O keys?** *Options → Controls → Key Binds → MultiClicker*. Hotkeys for modules, channels and profiles are set in the mod menu.

**How do I share my setup?** In **Profiles** copy a profile as one line of text; a friend pastes it in their Profiles. Your hotkeys and servers stay with you.

**Where are the settings?** `config/multiclicker.json`, profiles in `config/multiclicker/profiles/`, statistics in `config/multiclicker/stats.json`.

**Found a bug or have an idea?** Open an issue on [GitHub](https://github.com/Shamanalle/MultiClicker/issues).

> Many servers forbid auto clickers and AFK tools. Check the rules before using it there.

**[All settings and controls →](https://github.com/Shamanalle/MultiClicker#readme)** · [Changelog](https://github.com/Shamanalle/MultiClicker/blob/main/CHANGELOG.md) · [Report a bug](https://github.com/Shamanalle/MultiClicker/issues)
````

---

## 3. Russian description

Both sites have one description per project, so this block goes after the English text. On Modrinth put
it inside `<details><summary><b>🇷🇺 Русский</b></summary> ... </details>` (the "Create Modrinth project"
workflow does that). On CurseForge the Russian part is already at the end of `curseforge.html`.

````markdown
![MultiClicker: автокликер и помощник для AFK](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/banner.png)

Автокликер и помощник для AFK в Minecraft: нажимает атаку, использование и прыжок в заданном ритме, а модули берут на себя AFK-фермы, копание, огород и рыбалку. Только клиент, работает в одиночной игре и на серверах.

![Быстрый старт](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/header_quick_start.png)

1. Положите jar для своего загрузчика и версии Minecraft в `mods` (на Fabric и Quilt ещё [Fabric API](https://modrinth.com/mod/fabric-api)).
2. В мире **O** открывает меню, **I** включает и выключает мод.
3. Откройте **Профили → Пресеты**, выберите набор и нажмите **I**.

| Пресет | Что делает |
|---|---|
| ⚔️ **Моб-ферма** | Бьёт при полной зарядке со случайной задержкой, не трогает мирных мобов, питомцев и мобов с именем. Авто-еда и анти-АФК включены. |
| ⛏️ **Копание** | Держит клавишу атаки, авто-инструмент берёт кирку, останавливается при полном инвентаре. |
| 🎣 **Рыбалка** | Авто-рыбалка подсекает и забрасывает снова, пополнение хотбара меняет удочки. Авто-еда и анти-АФК включены. |
| 🌾 **Ферма** | Автоферма собирает созревший урожай вокруг и сажает заново, пополнение хотбара подкладывает семена. |

![Возможности](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/header_features.png)

**🖱️ Автокликер**
- Три канала: атака, использование и прыжок. Каждый нажимает или удерживает свою клавишу (постоянно или пока вы держите её сами), со своей скоростью, паузой, случайной задержкой и горячей клавишей.
- Скорость в тиках или в кликах в секунду. Случайная задержка: равномерная, колокол или естественная.
- Ждёт полной зарядки оружия (для PvP в стиле 1.8 можно выключить), умеет бить только с оружием в руке и ставится на паузу, пока вы едите, закрываетесь щитом или натягиваете лук.
- Добивание с Добычей: смертельный удар наносится оружием с лучшей Добычей из хотбара.
- Щадящий режим инвентаря для строгих серверов, задержка старта, лимиты атак и времени. Работает в фоне, когда окно игры не в фокусе.

**🎯 Цели**
- Игроки, враждебные, нейтральные и мирные мобы и прочие сущности включаются отдельно.
- Можно не трогать детёнышей, мобов с именем, питомцев и невидимых. Для копания целью могут быть и блоки.

**❤️ Выживание**
- Безопасность: остановить мод или выйти с сервера при низком здоровье, при любом уроне, при срабатывании тотема или когда рядом настоящий игрок (есть список игнорируемых друзей).
- Вторая рука: тотем при низком здоровье, еда при голоде, фейерверки с элитрами, факел с киркой, повреждённые предметы с «Починкой», иначе щит.
- Авто-еда: лучшая безопасная еда из хотбара или инвентаря. Никогда не открывает сундук, дверь или торговца, на которого вы смотрите.
- Авто-зелья: исцеление или регенерация при низком здоровье, огнестойкость в огне или лаве; пьёт или бросает.
- Авто-возрождение с координатами смерти в чате. Чередование «Починки»: повреждённые предметы с «Починкой» по очереди встают во вторую руку.

**⚙️ Автоматизация**
- Авто-рыбалка: подсекает при поклёвке через заданное время реакции и забрасывает снова. Останавливается до поломки удочки (или ждёт замены из хотбара). Показывает, в открытой ли воде поплавок: только там ловятся сокровища.
- Автоферма: пшеница, морковь, картофель, свёкла, незерский нарост, какао и сладкие ягоды собираются и сажаются заново, тростник, бамбук и ламинария срезаются над корнем, а пока ничего не созрело — костная мука.
- Пополнение хотбара: закончившиеся стаки и сломанные инструменты заменяются из инвентаря. Инструменты и удочки меняются до поломки, так что вещи с «Починкой» сохраняются.
- Анти-АФК (прыжок, приседание, взмах, взгляд по сторонам, шаг), авто-ходьба и очистка инвентаря по списку мусора.

**⛏️ Копание**
- Белый или чёрный список блоков, которые кликер может ломать, с иконками предметов и защитой стеблей тыквы и арбуза по умолчанию.
- Авто-инструмент берёт самый быстрый инструмент для блока с учётом Эффективности и пропускает почти сломанные.
- Останавливается при полном инвентаре и бережёт инструмент в руке.

**🌙 Сессия**
- Авто-переподключение: после потери связи снова заходит на сервер, загружает его профиль и включает мод.
- Цель сессии: убийства, улов, урожай, блоки, опыт… до заданного числа, с полосой прогресса; мод может остановиться, когда цель достигнута.
- Уведомления со звуком (и миганием окна на панели задач): полный инвентарь, инструмент вот-вот сломается, нет еды, сработал тотем, рядом игрок, поймана рыба. Важные можно отправлять и в Discord-вебхук.

**👀 HUD и меню**
- Страница обзора: состояние мода, сессия, цель и все модули на одном экране.
- Панель состояния: профиль, кл/с, удары, убийства, урон, улов, урожай, время сессии, цель, пинг, TPS, FPS и активные модули. Перетаскивается куда угодно в редакторе HUD, любой размер.
- Статистика за сессию, по серверам и за всё время: убийства по мобам, точный урон и DPS, улов по видам, урожай, блоки, скорость в час, живой график кл/с, история последних 20 сессий и экспорт в CSV.
- Цель, которую сейчас ударят, обводится, заливается или светится вашим цветом.
- Меню с поиском, фильтром активных модулей, сворачиваемыми карточками, отменой сброса (`Ctrl+Z`), подсказками со значением по умолчанию, вводом точных значений и полным управлением с клавиатуры. Подсказывает о конфликтах горячих клавиш. Подстраивается под любой размер окна.

**🔗 Ещё:** горячая клавиша для любого модуля, канала и профиля (и боковые кнопки мыши), профили, которые сами загружаются на нужном сервере, профиль одной строкой текста, чтобы поделиться. 13 языков.

![Скриншоты](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/header_screenshots.png)

| ![Обзор](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/menu_overview.png) | ![Настройки кликера](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/menu_clicker.png) |
|:-:|:-:|
| Обзор: мод, сессия и её цель на одном экране | Каждый модуль — карточка, у каждой настройки есть подсказка |
| ![Статистика](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/stats.png) | ![Редактор HUD](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/hud_editor.png) |
| Статистика с графиками и скоростью в час | Перетаскивайте и масштабируйте панель состояния |

Ещё больше в галерее.

![Загрузка: какой файл нужен?](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/header_downloads.png)

| Вы играете на | Файл |
|---|---|
| Fabric или Quilt 1.19 – 1.20.4 | `MultiClicker-fabric-…+1.19-1.20.4`, нужен [Fabric API](https://modrinth.com/mod/fabric-api) |
| Fabric или Quilt 1.20.5 – 1.21.11 | `MultiClicker-fabric-…+1.20.5-1.21.11`, нужен [Fabric API](https://modrinth.com/mod/fabric-api) |
| NeoForge 1.20.2 – 1.21.11 | `MultiClicker-neoforge-…+1.20.2-1.21.11` |
| Forge 1.19 – 1.20.1, NeoForge 1.20.1 | `MultiClicker-forge-…+1.19-1.20.1` |
| Forge 1.20.2 – 1.21.11 | `MultiClicker-forge-…+1.20.2-1.21.11` |
| 26.1 – 26.4.1 на Fabric, Quilt, NeoForge или Forge | `MultiClicker-…+26.1-26.4.1` (на Fabric и Quilt вместе с [Fabric API](https://modrinth.com/mod/fabric-api)) |

[Mod Menu](https://modrinth.com/mod/modmenu) на Fabric и Quilt — по желанию. Fabric 1.21.9 и новее требует Fabric Loader 0.17 или новее (0.20+ для 26.4+); Quilt — Quilt Loader 0.30 или новее. На Fabric 1.21.9 рисуется только подсветка «свечение».

![Частые вопросы](https://raw.githubusercontent.com/Shamanalle/MultiClicker/main/docs/images/ru/header_faq.png)

**Нужно ли ставить мод на сервер?** Нет. Мод клиентский: положите его только в свою папку `mods`. Работает в одиночной игре и на любом сервере.

**Можно переключиться на другое окно, пока он работает?** Да. Включите **Работать в фоне** в настройках кликера, и игра не встанет на паузу, когда окно потеряет фокус.

**Как сменить клавиши I и O?** *Настройки → Управление → Назначение клавиш → MultiClicker*. Горячие клавиши модулей, каналов и профилей задаются в меню мода.

**Как поделиться своими настройками?** В **Профилях** скопируйте профиль одной строкой текста, друг вставит её у себя. Ваши клавиши и серверы при этом останутся у вас.

**Где хранятся настройки?** `config/multiclicker.json`, профили — в `config/multiclicker/profiles/`, статистика — в `config/multiclicker/stats.json`.

**Нашли ошибку или есть идея?** Напишите на [GitHub](https://github.com/Shamanalle/MultiClicker/issues), можно по-русски.

> Многие серверы запрещают автокликеры и анти-АФК. Сначала проверьте правила.

**[Все настройки и управление →](https://github.com/Shamanalle/MultiClicker/blob/main/README.ru.md)** · [Список изменений](https://github.com/Shamanalle/MultiClicker/blob/main/CHANGELOG.ru.md) · [Сообщить об ошибке](https://github.com/Shamanalle/MultiClicker/issues)
````

---

## 4. Version fields

Upload every jar as its own version/file and tick the Minecraft versions of its range and the loader of the
jar: Fabric and Quilt for `MultiClicker-fabric-*`, NeoForge for `MultiClicker-neoforge-*`, Forge for `MultiClicker-forge-*` (Fabric 1.21.9 and newer: Fabric Loader 0.17+, mention it in the
changelog). Each jar is for every supported version of its range (`MultiClicker-fabric-<mod version>+1.20.5-1.21.11.jar`
covers 1.20.5 to 1.21.11); see `versions/bundles.txt`. Two jars go up more than once: `MultiClicker-<mod
version>+26.1-26.4.1.jar` once per loader (Fabric with Quilt, NeoForge, Forge), and the Forge jar for 1.19 – 1.20.1 also as
NeoForge 1.20.1. Modrinth refuses a file it already has, so the workflow adds a one-line marker file to each
of these copies.

**Version name:** `MultiClicker <mod version> for <versions> (<loader>)`, for example `MultiClicker 2.8.0 for 1.20.5–1.21.11 (Fabric)`
or `MultiClicker 2.8.0 for 26.1–26.4.1 (Forge)`.

**Version number:** `<mod version>+<Minecraft versions>-<loader>`, for example `2.8.0+1.20.5-1.21.11-fabric` or `2.8.0+26.1-26.4.1-forge`.

**Release channel:** Release.

**Dependencies:** Fabric jars (also on Quilt): Fabric API (required), Mod Menu (optional). NeoForge and Forge jars: none.

**Changelog:** the same text for every file. The release workflow uploads the section of the version from
`CHANGELOG.md` followed by the one from `CHANGELOG.ru.md`; for a hand upload copy those two sections.

Full history: https://github.com/Shamanalle/MultiClicker/blob/main/CHANGELOG.md

---

## 5. Upload checklist

1. Modrinth: create the project, set the fields from section 1, paste section 2 (add section 3 in a
   `<details>` block at the end), add the icon `common/src/main/resources/assets/multiclicker/icon.png`
   and the screenshots to the gallery (set `hud.png` as the featured image).
2. Upload the jars from the GitHub release as separate versions (section 4). A jar named for a range of
   Minecraft versions gets every supported version of the range.
3. CurseForge: the same text, the same files (one file per loader and jar).
4. Both sites review new projects; the review can take from a few hours to a few days.
5. Later versions can be uploaded by the release workflow itself. In the repository settings
   (*Settings → Secrets and variables → Actions*) add the variables `MODRINTH_ID` and `CURSEFORGE_ID`
   (the project ids shown on each site) and the secrets `MODRINTH_TOKEN` (Modrinth → Settings → PATs,
   with the *Create versions* scope) and `CURSEFORGE_TOKEN` (CurseForge → API tokens). From then on every
   release also uploads its jars to both sites, with the changelog of that version in English and
   Russian. A site whose token is missing is skipped.
6. If uploads fail (Modrinth allows only so many versions a day), run *Actions → Upload to stores → Run
   workflow* with the tag. It skips the files a site already has, so nothing is uploaded twice; *only*
   limits it to some jars (`forge:1.19-1.20.1 neoforge:26.1-26.4.1`) and *stores* to one site. CurseForge uploads
   made before this workflow existed are not known to it: pick *modrinth* for those.
7. After the texts or the screenshots change, run *Actions → Modrinth page → Run workflow*: it sends the
   summary and sections 2 and 3 to Modrinth and replaces its gallery. On CurseForge paste
   `curseforge.html` again (HTML source view) and upload new screenshots by hand. The first image in the
   CurseForge gallery, marked featured, is `docs/images/curseforge_featured.png` (16:9, the shape of the
   CurseForge viewer): CurseForge shows it above the description, so `curseforge.html` starts without a banner.
8. GitHub: *Settings → General → Social preview* takes `docs/images/social_preview.png` (1280×640), the
   picture shown when the repository link is posted in Discord, Telegram and elsewhere.
