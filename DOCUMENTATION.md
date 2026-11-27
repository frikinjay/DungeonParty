# Dungeon Party documentation

Dungeon Party runs parties on the server. Players without the mod can use every command and still see party tags and
colours in chat, in the tab list and over heads. Players with the mod also get the party screen, the party HUD and
pings on the maps. It needs Dungeon Config.

## Keys

| Key | What it does |
|---|---|
| <kbd>O</kbd> | Open the party screen (moves to I or ' when another key already uses O) |
| Mouse side button | Ping what you're looking at |
| unbound | Party chat mode on or off, party HUD on or off |

## Ranks

| Rank | Can |
|---|---|
| Owner | Everything officers can, plus rename the party, set its tag and colour, promote and demote, hand the party over and disband it |
| Officer | Invite players, handle join requests, kick members of a lower rank, change the description and party settings, manage allies and enemies, set or clear the home |
| Member | Party chat, the party home, pings |

Ranks are checked again when a command runs, so officers can't kick their equals.

## Commands

Players:

| Command | What it does |
|---|---|
| `/party` or `/party info` | Your party |
| `/party list` | All parties |
| `/party create <name>` | Start a party |
| `/party disband` | Disband your party (owner) |
| `/party invite <player>` | Invite a player; they get a clickable message |
| `/party accept [party]`, `/party decline [party]` | Answer an invite |
| `/party join <party>` | Join an open party, or ask to join a closed one |
| `/party requests [accept\|deny <player>]` | Join requests |
| `/party leave` | Leave your party |
| `/party kick <player>`, `promote <player>`, `demote <player>` | Manage members |
| `/party transfer <player>` | Hand the party over |
| `/party rename <name>`, `tag [tag]`, `description <text>`, `color <color>` | Party details |
| `/party ally add\|remove <party>` | Alliances, which both parties have to agree to |
| `/party enemy add\|remove <party>` | Enemies, shown in red |
| `/party chat [message]`, `/party allychat [message]` | Switch chat mode, or send one message |
| `/pc <message>` | Party chat shortcut (`pcCommand`) |
| `/party home`, `sethome`, `delhome` | Party home, with a warm-up and a cooldown |
| `/party ping` | Ping what you're looking at |

Admins (`dungeonparty.admin`, level 2 by default):

| Command | What it does |
|---|---|
| `/party admin list` | Every party with its members |
| `/party admin disband <party>` | Disband any party |
| `/party admin join <player> <party>` | Put a player in a party |
| `/party admin kick <player>` | Take a player out of their party |
| `/party admin setowner <player>` | Make a player the owner of their party |
| `/party admin rename <party> <name>` | Rename any party |
| `/party admin import ftbteams\|openpac` | Run an import again |

## Permissions

| Node | Default | What it allows |
|---|---|---|
| `dungeonparty.create` | `createPermissionLevel` (0) | Starting a party |
| `dungeonparty.home` | 0 | Using the party home |
| `dungeonparty.ping` | 0 | Pinging |
| `dungeonparty.admin` | `adminPermissionLevel` (2) | `/party admin` and managing any party |
| `dungeonparty.max_members` (number) | `maxMembers` | Party size, read from the owner |

LuckPerms and any other mod that uses NeoForge's permission API or fabric-permissions-api can set them; number nodes
are LuckPerms meta. Without one, each node falls back to the vanilla level shown.

## Pings

A ping marks the block or mob you're looking at, up to `pingRangeBlocks` away. The server traces the look itself, so a
ping can't be faked. Party members with the mod see a marker with the pinger's name in the world, a pin on Dungeon Map
and Dungeon Minimap, and a line under the minimap; players without the mod get a chat line with the coordinates. A
ping lasts eight seconds by default (the `seconds` property of `ping` in the style sheet).

## Scoreboard teams

With `scoreboardTeams` on, each party is mirrored to a vanilla scoreboard team. That is how the tag and colour reach
players without the mod, and how friendly fire follows the party's setting.

## Shared quests

- **FTB Quests.** With FTB Teams installed, every party gets a matching FTB party, so FTB Quests shares progress inside
  it. Dungeon Party stays in charge and moves online members in and out as they join and leave. A party imported from
  FTB Teams keeps its old FTB team, so its progress carries over (`shareFtbQuests`).
- **Trailmark.** Parties are Trailmark quest teams (`shareTrailmarkQuests`).

## Switching from FTB Teams or Open Parties and Claims

- The first time a world starts without FTB Teams or OPAC, Dungeon Party reads what they left in the world folder
  (`world/ftbteams`, `world/data/openpartiesandclaims/parties`) and rebuilds every party: members and ranks, names,
  colours, descriptions, open parties, allies and player names.
- Party ids are kept, so Dungeon Claims can give each party its land.
- Players already in a Dungeon Party party stay where they are.
- `/party admin import ftbteams|openpac` runs an import again.
- While those mods aren't installed, their commands keep working: `/ftbteams party create|invite|join|leave|kick|promote|demote|transfer_ownership|allies|info|disband`,
  `/ftbteams info|list|msg`, `/oparties` (or `/openpac-parties`) `create|destroy|invite|join|leave|kick|transfer|ally|chat|about`,
  and `/opm`.
- `importOnStart` and `otherModCommands` switch either part off.

To keep OPAC for its claims and let Dungeon Party run the parties, set `primaryPartySystem = "dungeonparty"` in OPAC's
server config. OPAC's party claims then follow Dungeon Party's members, allies count as allies, and officers and owners
manage the party's claim settings.

## On the maps

| Mod | What shows |
|---|---|
| Dungeon Map, Dungeon Minimap | A Party page in the map's top bar, members on the map, the home pinned to the minimap's edge |
| JourneyMap, Xaero's Minimap | The home and members' positions as temporary waypoints in the party colour, never written to those mods' files |
| Dungeon Claims | Land is claimed per party |
| Trailmark | Parties are quest teams |

## Settings

`config/dungeonparty/dungeonparty.json5`, or the in-game settings screen. Party rules come from the server; the HUD
settings are each player's own.

| Setting | Default | What it does |
|---|---|---|
| `maxMembers` | `8` | Most players in one party |
| `inviteMinutes` | `5` | How long invites, join requests and ally requests stay open |
| `maxAllies` | `5` | Most allied parties per party (0 turns alliances off) |
| `tagLength` | `5` | Longest party tag (0 turns tags off) |
| `scoreboardTeams` | `true` | Put each party on a vanilla scoreboard team, so its tag and colour show in chat, the tab list and over heads for everyone (vanilla clients too), and friendly fire follows the party setting |
| `friendlyFireByDefault` | `false` | New parties let members hurt each other |
| `shareStatus` | `true` | Send party members each other's health, dimension and (when the party allows it) position for the party HUD and maps |
| `pcCommand` | `true` | Also register /pc as a shortcut for party chat |
| `pings` | `true` | Members can ping a spot or mob for their party |
| `pingRangeBlocks` | `160` | How far a ping reaches |
| `pingCooldownMillis` | `750` | Shortest time between two pings from one player |
| `homes` | `true` | Parties may set a home and teleport to it |
| `homeCooldownSeconds` | `60` | Wait between home teleports for players who aren't admins |
| `homeWarmupSeconds` | `3` | Stand still this long before a home teleport happens (0 teleports at once) |
| `homeAcrossDimensions` | `false` | Players may teleport home from another dimension |
| `createPermissionLevel` | `0` | Permission level needed to create a party (0 everyone) |
| `adminPermissionLevel` | `2` | Permission level for /party admin |
| `importOnStart` | `true` | Bring parties over from FTB Teams or Open Parties and Claims the first time a world starts without those mods |
| `otherModCommands` | `true` | Answer /ftbteams and /oparties when those mods aren't installed, so players' habits keep working |
| `shareFtbQuests` | `true` | With FTB Teams installed, keep matching FTB parties so FTB Quests shares progress inside a party |
| `shareTrailmarkQuests` | `true` | Parties are Trailmark quest teams, so members share Trailmark quest progress |
| `shareStyle` | `false` | Send this server's config/dungeonparty/style.css to players, who choose whether it or their own wins |
| `hud` | `true` | Show your party members' faces and health on screen |
| `hudAnchor` | `"MIDDLE_LEFT"` | Where the party HUD sits |
| `hudOffsetX` | `6` | Distance from the side |
| `hudOffsetY` | `0` | Distance from the top or bottom |
| `hudScalePercent` | `100` | Size of the party HUD |
| `hudShowSelf` | `false` | Include yourself in the party HUD |
| `hudShowHealth` | `true` | Show health bars on the party HUD (off leaves just faces and names) |
| `hudShowOffline` | `false` | Include members who are offline |
| `hudMaxMembers` | `8` | Most members listed |
| `outlineMembers` | `false` | Outline party members in your party colour when you can see them |
| `styleSource` | `"LOCAL_FIRST"` | Which style sheet wins when a server sends one: yours (config/dungeonparty/style.css) or the server's. Local Only ignores the server's. |
| `menuBackground` | `""` | Picture, animated GIF or video behind this settings menu: a file in config/dungeonparty/bg, a link, a link to a .txt list of links, or empty for a random one from that folder (none turns it off) |
| `menuBackgroundBlurPercent` | `0` | How strongly the menu background is blurred, 0 for sharp |
| `menuBackgroundDimPercent` | `55` | How much the menu background picture is darkened |
| `menuBackgroundFps` | `30` | Frame rate for video and animated GIF menu backgrounds |
| `menuMusic` | `""` | Music while this settings menu is open: a file in config/dungeonparty/bgmusic, a link, or empty for random tracks from that folder (none turns it off) |
| `menuMusicVolumePercent` | `30` | Volume of the settings menu music |

## Styling

Every part of the party screen and HUD can be restyled in `config/dungeonparty/style.css`. `presets/dungeons.css` is
the reference, `@import "presets/vanilla.css";` gives a vanilla look, and each player's `styleSource` decides whether
their sheet or the server's wins.

## For mod developers

Server: `com.frikinjay.dungeonparty.api.DungeonPartyApi`, with events in `PartyEvents`.

```java
if (DungeonPartyApi.isRunning()) {
    DungeonPartyApi.partyOf(player.getUUID()).ifPresent(party -> ...);   // PartyInfo: id, name, tag, colour, owner, members
    boolean friends = DungeonPartyApi.sameParty(a, b) || DungeonPartyApi.areAllies(a, b);
    DungeonPartyApi.tell(partyId, Component.literal("The raid starts in 5 minutes"));
}
PartyEvents.listen(new PartyEvents.Listener() {
    @Override
    public void joined(PartyInfo party, UUID player) { ... }   // also created, disbanded, left, roleChanged, changed, allied
});
```

Client: `com.frikinjay.dungeonparty.api.client.DungeonPartyClientApi` (`inParty`, `partyId`, `partyName`,
`partyColor`, `members`, `isPartyMember`, `status` for a member's health and position, `openScreen`).

The API's source is in [src/main/java/com/frikinjay/dungeonparty/api](src/main/java/com/frikinjay/dungeonparty/api).
