<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/xDZbg47/better-punching.png" alt="Better Punching Banner"></p>

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt=""></p>

# Better Punching

[![GitHub License](https://img.shields.io/github/license/darkorg69/better-punching)](https://github.com/Darkorg69/Better-Punching?tab=MIT-1-ov-file)

[![CurseForge Downloads](https://img.shields.io/curseforge/dt/531064?logo=curseforge)](https://www.curseforge.com/minecraft/mc-mods/better-punching)
[![Modrinth Downloads](https://img.shields.io/modrinth/dt/better-punching?logo=modrinth)](https://modrinth.com/mod/better-punching)

A mod that overhauls punching and block-breaking mechanics in Minecraft.

## 📖 About

Better Punching completely overhauls vanilla punching and block-breaking mechanics. Wood needs an axe, stone needs a pickaxe. Punching bare-handed hurts you.
Glass shatters and cuts you. Cactus pricks you. Fire fights back. Lava is dangerous — you can catch fire if you are not careful.

It is not just an early-game tweak — it changes how every block, tool, and careless punch feels for the whole playthrough. A small set of Flint tools keeps the
first days fair, while the new tool and effect rules keep block interactions realistic.

**Requires Light Config:**
[![CurseForge](https://img.shields.io/badge/CurseForge-Light%20Config-F16436?logo=curseforge)](https://www.curseforge.com/minecraft/mc-mods/light-config)
![Modrinth: coming soon](https://img.shields.io/badge/Modrinth-coming%20soon-lightgrey?logo=modrinth)

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 📘 Features

- **No more tree punching** — wood requires an axe/hatchet. Bare-handed attempts inflict the **Splinter** effect and damage.
- **Tool-gated breaking** — blocks that require a correct tool cannot be broken without one. Bare hands also cause **Weakness**, **Mining Fatigue**, and damage.
- **Glass** — glass blocks shatter instantly. Breaking it bare-handed causes **Bleeding** and damage.
- **Cactus** — sneak (or hold any item) to harvest cactus by hand; otherwise it inflicts **Splinter** and damage.
- **Hot blocks** — Fire, Magma Block, Campfire, and other hot blocks set you on fire when punched.
- **Hot fluids** — Lava sets you on fire when you punch through it.
- **Primitive tools** — a Flint Hatchet, Spade, Pick, and Dagger bridge the gap before stone tools.

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 🧭 How It Works

Each rule below shows what happens when you punch the wrong block and how to break it properly.

### Wood requires an axe

Bare-handed wood is blocked and applies **Splinter** and damage. Use an axe or the Flint Hatchet.

<img src="https://raw.githubusercontent.com/Darkorg69/Better-Punching/1.20.1/docs/gifs/wood.gif" alt="Punching wood bare-handed" width="640">

### Stone and ores need a pickaxe

Stone, ores, and other tool-gated blocks cannot be broken bare-handed. Wrong punches apply **Weakness**, **Mining Fatigue**, and damage.

<img src="https://raw.githubusercontent.com/Darkorg69/Better-Punching/1.20.1/docs/gifs/stone.gif" alt="Punching stone bare-handed" width="640">

### Glass shatters and cuts

Glass shatters instantly. Breaking it bare-handed applies **Bleeding** and damage.

<img src="https://raw.githubusercontent.com/Darkorg69/Better-Punching/1.20.1/docs/gifs/glass.gif" alt="Breaking glass bare-handed" width="640">

### Cactus is sharp

Sneak or hold any item to harvest cactus safely. Otherwise it applies **Splinter** and damage.

<img src="https://raw.githubusercontent.com/Darkorg69/Better-Punching/1.20.1/docs/gifs/cactus.gif" alt="Punching cactus bare-handed" width="640">

### Fire fights back

Fire in your punch line sets you on fire, even if you are breaking a block behind it.

<img src="https://raw.githubusercontent.com/Darkorg69/Better-Punching/1.20.1/docs/gifs/fire.gif" alt="Punching through fire" width="640">

### Lava is dangerous

Punching through lava sets you on fire. Watch where you aim.

<img src="https://raw.githubusercontent.com/Darkorg69/Better-Punching/1.20.1/docs/gifs/lava.gif" alt="Punching through lava" width="640">

<details>
<summary>Tags used by the mod</summary>

- `betterpunching:wood`
- `betterpunching:glass`
- `betterpunching:cactus`
- `betterpunching:requires_correct_tool`
- `betterpunching:has_no_correct_tool`

Vanilla `requiresCorrectToolForDrops` is respected; these tags and the config lists only override it.
</details>

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## ✨ Effects

- **Bleeding** — applied when you break glass bare-handed.
- **Splinter** — applied when you punch wood or cactus bare-handed.

![Mod Effects](https://i.ibb.co/Ss4PjWN/mod-effects.png)

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 🧰 Items

- The **Flint Hatchet** is a smaller axe. It has 50% less durability and damage compared to a Stone Axe.  
  ![Flint Hatchet](https://i.ibb.co/KX6sWSJ/hatchet.png)
- The **Flint Spade** is a small shovel. It has 50% less durability compared to a Stone Shovel.  
  ![Flint Spade](https://i.ibb.co/bsPGMQj/spade.png)
- The **Flint Pick** is a small pickaxe. It has 50% less durability compared to a Stone Pickaxe.  
  ![Flint Pick](https://i.ibb.co/gwB5cBw/pick.png)
- The **Flint Dagger** is a lightweight weapon. It has 40% less damage, 50% less durability and 100% more attack speed
  than a Stone Sword.  
  ![Flint Dagger](https://i.ibb.co/d5FCQRC/dagger.png)

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## ⚙️ Configuration

Everything is configurable through [Light Config](https://github.com/Darkorg69/Light-Config). The files are created in `serverconfig/betterpunching/` inside each
world and are hot-reloaded while the game is running.

- `gameplay-server.toml` — wood, cactus, glass, damage, and fire behavior.
- `effects-server.toml` — effect toggles, durations, and damage.
- `block-overrides-server.toml` — wood/cactus/glass lists and hot blocks/fluids.
- `tool-overrides-server.toml` — correct-tool overrides.

Open the files after the first launch. Every option is commented and self-explanatory.

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 🔌 Mod Compatibility

Better Punching is compatible with tooltip mods like Jade.

It directly patches the `requiresCorrectToolForDrops` method, so other mods see the same requirements.

Jade hides unbreakable blocks by default. It's recommended to enable **Show Unbreakable** in Jade's plugin settings while using this mod.

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 🧩 Block Compatibility

| Problem                             | Fix                                                                                       |
|-------------------------------------|-------------------------------------------------------------------------------------------|
| My wood is not treated as wood      | Add it to `betterpunching:wood` tag or `woodWhitelist` config.                            |
| My glass is not fragile             | Add it to `betterpunching:glass` tag, a glass convention tag, or `glassWhitelist` config. |
| My cactus-like block is not handled | Add it to `betterpunching:cactus` tag or `cactusWhitelist` config.                        |
| A block should require a tool       | Add it to `betterpunching:requires_correct_tool` tag or `requiresCorrectTool` config.     |
| A block should be punchable         | Add it to `betterpunching:has_no_correct_tool` tag or `hasNoCorrectTool` config.          |
| A block should ignite the player    | Add it to `hotBlocks` or `hotFluids` configs.                                             |
| A block is handled by mistake       | Add it to the matching `*Blacklist` config.                                               |

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 💡 FAQ's

**Q:** Experiencing bugs/issues while using the mod?  
**A:** Please, submit your bug/issue report [here](https://github.com/Darkorg69/Better-Punching/issues).

**Q:** Can I include this mod in my modpack?  
**A:** Yes!

**Q:** Can I change the behaviour?
**A:** Yes, everything is configurable through Light Config. See the Configuration section above.
