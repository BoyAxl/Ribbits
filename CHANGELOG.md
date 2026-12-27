# Ribbits Fabric 26.4.x - 1.0.7

## 🚀 Minecraft 26.4

- ⬆️ Ported Ribbits to **Fabric for Minecraft 26.4 and 26.4.1**.
- 🥚 Dispensers now click and puff smoke when they place a Ribbit from a spawn egg, like with vanilla eggs.
- 🏡 Ribbit villages keep the same layouts as in 26.3.
- 💾 Worlds with Ribbit villages from 26.3 still load.

# Ribbits Fabric 26.3.x - 1.0.6

## 🚀 Minecraft 26.3

- ⬆️ Ported Ribbits to **Fabric for Minecraft 26.3**.
- 🏡 Ribbit villages keep the same layouts as in 26.2.
- 💾 Worlds with Ribbit villages from 26.2 still load.

# Ribbits Fabric 26.2.x - 1.0.5

## 🌙 Cozy Nights

- 🛏️ Ribbits that get stuck on the way to a bed or carpet now step away and try again, instead of standing still until dawn.
- ⏱️ Beds and carpets a Ribbit could not reach can be tried again after a minute once a path opens, instead of being ruled out for the whole night.
- 🪷 Ribbits no longer get trapped underwater below lily pads.
- 🌿 Ribbits no longer hang from vines all night.

# Ribbits Fabric 26.2.x - 1.0.4

## 🚀 Minecraft 26.2

- ⬆️ Ported Ribbits to **Fabric for Minecraft 26.2**.
- 🧩 YUNG's API is no longer a separate download. The part Ribbit villages need is included, with credit.
- 💾 Villages saved by the 26.1.x versions still load.

## 🏡 Ribbit Villages

- 🐸 Houses and paths now stay inside the swamp and near the height of the village center.
- 🔁 When a village comes out too small, other layouts are tried on the same site and the best one is kept.
- 🎣 Merchant and Fisherman houses get priority when a layout is missing them.
- 🌳 Trees no longer generate against houses and paths, so doors stay clear.

These village changes only apply to newly generated chunks.

## 🧺 Fixes

- 🪷 Lily pads no longer stay on land when a village path or house replaces the water below them (new chunks), and giant lily pads no longer flicker on solid ground.
- 📖 Mossy oak stairs, slabs, fences, fence gates, and doors now unlock in the recipe book when you get mossy oak planks.
- 🌐 Fixed the Simplified Chinese translation, which did not load.
- 🧱 Block names in the inventory now use the selected language instead of always English.
- 🗣️ Translated the config screen into every language the mod supports.
- 🔗 Support links now point to this port instead of the original mod.

# Ribbits Fabric 26.1.x - 1.0.3

- 🔗 Switched to the official YUNG's API for Fabric 26.1.2, which became a required dependency.

# Ribbits Fabric 26.1.x - 1.0.2

## 🌙 Cozy Nights

- 🛏️ Ribbits look for a free bed at night, or wait on an indoor carpet when there is none.
- 💤 Added resting poses, including variants for rain, Fisherman Ribbits, and Pride Ribbits.
- 🚪 Ribbits only open and close the doors on their path.
- 🧭 Improved how they get around boats, other Ribbits, and blocked paths.

## 🎉 Village Life

- 🌈 Pride Ribbits can gather and parade around their village.
- ✨ Sorcerers can cast their magic while resting, and their spell particles glow.
- 🎣 Fisherman Ribbits can be pushed around normally while fishing.
- 🐸 Ribbits roam closer to their village during the day.

# Ribbits Fabric 26.1.x - 1.0.0

## 🐸 Tiny Frog Villages

- 🌿 Ported Ribbits to **Fabric for Minecraft 26.1.x**.
- 🏡 Kept Ribbit villages generating with their homes, bridges, decorations, and little village life intact.
- 🧭 Preserved the original village structure flow while keeping the required YUNG-style generation support local to this port.

## 🎒 Ribbit Friends

- 🐸 Restored Ribbit professions, spawn eggs, merchant behavior, fishing, gardening, sorcerer buffs, music sessions, umbrellas, and animations.
- 🎵 Kept band behavior, instruments, custom sounds, and synced music playback working on the updated Fabric stack.
- 🛒 Added vanilla-friendly trading stillness so merchant Ribbits stay put while their trade screen is open.

## 🧱 Blocks, Items, And Decorations

- 🍃 Restored Ribbit village blocks and decorative items, including mossy oak pieces, stools, drums, maracas, party hats, and village props.
- 🧺 Fixed missing English display names so items and blocks show friendly names instead of raw translation ids.
- 🥚 Fixed Ribbit spawn eggs so each egg keeps its intended Ribbit variant data when used normally or in spawners.

## 🦎 Fabric 26.1.x Port Work

- 🧩 Updated the project to a focused Fabric-only layout for the 26.1.x port.
- 🦎 Updated GeckoLib integration and resource paths for the current animation system.
- 🧵 Updated Cloth Config and Fabric API compatibility for Minecraft 26.1.x.
- 🧹 Removed unused multiloader leftovers and cleaned the project for a first public release.

## 🧪 Tested

- ✅ Built successfully for **Minecraft 26.1.2** on Fabric.
- ✅ Verified in the TESTFABRIC instance.
- ✅ Checked Ribbit village locating/generation, spawn eggs, merchant interaction, buffs, music, fishing, item names, and core animations.

## 💚 Credits

- 🌱 Original Ribbits mod, concept, art, assets, and design by the original creators: **Joosh**, **YUNGNICKYOUNG**, **HellionGames**, **Refresh Studios**, and associated original contributors.
- 🛠️ Original project: https://github.com/yungnickyoung/Ribbits
- 🐸 Official CurseForge page: https://www.curseforge.com/minecraft/mc-mods/ribbits
- 🧰 YUNG's API / YUNG-GANG: https://github.com/YUNG-GANG/YUNGs-API

This is an unofficial Fabric 26.1.x port made to keep Ribbits playable on newer Minecraft versions while preserving the spirit of the original mod.
