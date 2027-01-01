## 1.2.2

- Fixed aura nodes being invisible without goggles and too dim with them.
- Fixed wisps being too dim.
- Fixed magic mirrors not linking, or losing their link, when the other mirror is far away. (#845)
- Fixed the recharge pedestal draining nodes forever when a wand is almost full. Filling a wand by hand now reaches the top too. (#846)
- If JEI is too old, the game now tells you to update it instead of crashing when you join a world. (#836)
- For addon makers: custom wands and focus pouches, golem names, crimson portal and ritual events, and smelter capacity and bonus essentia through data packs.

## 1.2.1

- Fixed a crash on startup with Iron's Spells 'n Spellbooks, and with other mods that also change lecterns. (#834)

## 1.2.0

### Added

- Added a Christmas resource pack: loot crates look like presents, the hungry chest like a snowman and the infernal furnace like gingerbread. It turns on by itself from December 24 to 26, and you can turn it off in the resource pack menu. By Bocha.
- Added the Light spell part. It leaves a small flame that lights up the area, or makes a creature glow. (#822)
- The focal manipulator tells you why a spell can't be inscribed, and when it's waiting because the aura ran dry.
- The Ward focus can protect machines and containers. You can turn this off in the config.
- You can write a label with a filled jar, not only with a phial. (#689)
- The golem press can be built mirrored, and with a chipped or damaged anvil. You get the same anvil back when you break it. (#718)
- The Hoe of Growth works on nether wart and mana pods. (#809)
- Added chiseled silverwood planks, by Bocha. (#739)
- Enchanted items have aspects from their enchantments. (#785)
- Nodes in a jar show their aspects.
- Aspect popups show through glass.
- Added `/thaumaturge node_jar` to give a node in a jar.
- The hungry chest counts as a wooden chest in recipes and for other mods, by Black_Moss.
- Full Japanese translation by Twister716, full Korean translation by Eisus, and updated Simplified and Traditional Chinese translations by Black_Moss.
- Added server options for how hard the Arcane Levitator pushes Sable contraptions at each range, and for whether it can push contraptions attached to its own. (#609, #610)
- Put a Thaumonomicon on a lectern to read it there. Sneak and right-click with an empty hand to take it back. (#810)
- Added a server option for instant scanning with the Thaumometer. (#611)
- Added a server option to ignore chosen recipe types when working out the aspects of items. (#798)
- Added spell damage and spell cooldown reduction attributes for other mods and datapacks, and `/thaumaturge wand fill` and `/thaumaturge wand add` to recharge held wands. (#756)
- Research icons can use items with custom data, for addons and datapacks. (#752)
- Added Netherite Fortress armor, by ordeaux. Scan some netherite, then infuse a Fortress piece with a netherite ingot, a netherite upgrade template and salis mundus. The piece keeps its enchantments, trim and mask. (#575)
- Added three masks that only fit the Netherite Fortress helm. With the piglin mask, piglins and brutes leave you alone until you touch their chests or gold, and hoglins back away. The ghast mask puts out fires close to you and lets you drift down when you jump off a ghast. The wither mask turns the wither effect into strength, but adds a bit of warp. (#575)
- Added the Purifying Splash Potion. It turns tainted animals and villagers back to normal, and pets keep their name and owner. It also washes off Flux Taint. (#614)
- Infusion recipes in datapacks can use `keep_components` to upgrade an item without losing its enchantments and other data.
- Addons can react when a spell is cast, make one aspect cheaper on a wand, change or stop warp effects, and raise or lower the aura of a chunk, by Oculifelis.

### Changed

- Curse, Vinculum, Echo, Fan and Scatter are back to their normal strength and cost. They were cut too much in 1.1.1.
- Foci made before the 1.1.1 spell limits work again. The extra parts just do nothing.
- Spells fly through grass, flowers and other plants instead of stopping on them. (#765)
- Break and Ward spells cost nothing in creative.
- Spells that change a big area start with the blocks closest to your target.
- Vanilla armor trims can't be put on Thaumaturge armor anymore, because they looked broken. Arcane and occult trims fit all of it. Trims you already have stay. (#644)
- Thaumium fortress armor gets bulkier with every piece you wear, and every piece adds more armor and toughness.
- Thaumium fortress armor also protects mobs that wear it. (#737)
- Fixed several recipes. The golem fetter uses a block of redstone instead of a beacon. Elemental tools, the morphic resonator, the vis generator and the Verdant Heart Charm use rare earth. The stabilizer uses redstone inlay, the void metal essentia smeltery starts from a basic one, and sanity soap is made from a block of flesh.
- Metal clusters can be made from both ore blocks and raw metal.
- Turning iron and gold nuggets into more nuggets costs more, because you could use it to duplicate ingots. (#795)
- If a recipe accepts several items, the result gets its aspects from the cheapest one. Before, it depended on which one the game listed first and could change between restarts. By PrecociouslyDigital.
- Brainy zombies don't spawn on mushroom islands or in the deep dark anymore, by kd8lvt.
- Pechs can sell the Amulet of Vis, the apprentice's ring, totems of undying, compasses and spectral arrows.
- Firebats drop gunpowder, unless they were summoned.
- Taint seeds drop vitium crystals.
- Golems can't be tainted.
- Eldritch eyes go on the side of the obelisk you click. (#770)
- Emptying a jar or alembic that's already empty makes no sound. (#773)
- The infusion matrix slowly spins while it's idle. (#754)
- The essentia reservoir holds 1000 essentia, as much as four jars.
- The mod is called 神秘使 in Simplified Chinese, by Black_Moss.
- Aura nodes can sit in water. Hungry nodes still can not. (#571)
- Once you have scanned water, the Thaumometer looks through it at what is underneath. (#584)
- Aspect names in tooltips also say what they mean, like Aer (Air). You can turn this off in the client options. (#729)
- The Everfull Urn gives 25 mB of water per tick instead of 5, for the same vis per second. (#746)
- Fortress armor also protects against frost and lightning, half as much as against fire. (#728)
- Cast on yourself, the Air spell part throws you where you look. It only works once until you touch the ground. (#613)
- When a Vinculum stun ends, the target can't be stunned again for 5 seconds. (#738)
- Void metal tools and the Primal Crusher mine faster than netherite. (#563)
- The Arcane Levitator pushes Sable contraptions harder at short ranges. (#609)

### Models and Textures

- New essentia smeltery textures and new brass, thaumium and void metal block textures, by Bocha.
- New bellows texture, by Bocha.
- Greatwood and magic oak trees have their old shape back, and the spell table has its old colors back.
- New models for the two essentia transfusers: a nozzle for filling and a wide collector for emptying. Their windows take the color of the essentia going through. They also had each other's model before, found by ItsLumine.
- New model and icon for the arcane bore.
- New model for the Mnemonic Matrix, and it glows in the dark now.
- New models and icons for the automated crossbow and the advanced one. The bowstring snaps when they shoot and gets pulled back, and you can see an arrow on top while they have ammo.
- You can see the brain inside the jar of the advanced automated crossbow.
- New look for the Apprentice's armor, worn and in the inventory.
- New 3D model for the Void Thaumaturge armor, by ordeaux. (#573)
- Arcane and occult trims sit right on Void Thaumaturge armor now, and it shows its trim in the inventory too.
- The arcane bore looks down when it is switched off.
- Brighter Fortress armor and Thaumium Shield, by ordeaux. (#574)

### Fixed

#### Crashes

- Fixed all aspects breaking when another mod has a recipe that gives nothing, by ixDarkLorD.
- Fixed getting kicked when you cheat in a bookmarked aspect from JEI. (#751)
- Fixed getting kicked when an item with aspects is in Cyclic's storage bag. (#814)

#### Items and crafting

- Fixed ingots, storage blocks and other items you can craft back and forth losing their aspects.
- Fixed the arcane workbench refusing recipes from other mods that change their result, like backpack upgrades.
- Fixed Burrowing ignoring the other enchantments on the tool, block statistics and ore experience.
- Fixed Thaumaturge pickaxes getting less amethyst than vanilla ones.
- Fixed container scans with the Thaumometer skipping bags from the Scout mod.
- Fixed tools and other items getting the wrong aspects from recipes that only change them, like tool trims.
- Fixed infusion recipes from other mods and datapacks not being able to repair an item fully. (#817)

#### Essentia and devices

- Fixed the golem press using tools and weapons as if they were shears. Item filters that match by tag had the same problem. (#762)
- Fixed the golem press not taking parts from some modded storages.
- Fixed redstone relays not updating their signal when you change them, their numbers floating in the wrong place, and their torches not glowing. (#778, #780, #782)
- Fixed raw tin, lead and silver giving nothing extra in the infernal furnace.
- Fixed golems getting stuck on a job they can only partly reach.
- Fixed relays, energized nodes and other devices looking wrong until you rejoin. (#799)
- Fixed alembics and essentia buffers not showing what's inside, or showing it on the wrong side, on moving structures. (#740, #741)
- Fixed blocks making no sound when you place them against a crucible or an everfull urn. (#776)

#### Aura, nodes and world

- Fixed water destroying nodes.
- Fixed nodes slowly fading after taking from another node, even on an advanced node stabilizer. (#806)
- Fixed a node never getting an aspect back once it hit zero. (#734)
- Fixed the recharge pedestal draining nodes completely with better wands. Only the basic iron capped wooden wand does that. (#743)
- Fixed the Amulet of Vis wasting aura on a wand that's already full.
- Fixed vis crystals being very rare in worlds that are taller than normal.
- Fixed Exchange spells and flux rifts removing warded blocks. (#750)
- Fixed labyrinths breaking on servers with a small world size or world border. (#719)
- Fixed monsters piling up in the Outer Lands every time you come back. (#775)
- Fixed flux rifts spawning wisps without any limit. (#793)
- Fixed crimson cultists sinking in water. (#748)

#### Wands and equipment

- Fixed spells not using the vis of a wand in your offhand. (#763)
- Fixed the wand dial showing the wrong cost with copper and silver caps, by Oculifelis.
- Fixed Echo repeating its own echoes. (#736)
- Fixed spells not coming out of the tip of the wand in third person. (#783)
- Fixed Traveller's boots losing their speed when you sneak.
- Fixed the thaumostatic harness not fitting in the back slot.
- Fixed spells not casting when another mod makes them free. (#818)

#### Research and Thaumonomicon

- Fixed the advanced alchemical furnace unlocking from the wrong research entry.
- Fixed the Thaumonomicon having no opening sound, and its category buttons sounding like a crossbow. (#767, #769)
- Fixed tooltips drawing behind the items of a recipe popup. (#774)
- Fixed typos in the book, and the book saying that essentia buffers hold 8 essentia instead of 10.
- Fixed research not updating anymore after thousands of scans, by Oculifelis.

#### Effects and visuals

- Fixed essentia streams still flowing long after the jar is empty.
- Fixed the hungry chest texture being upside down.
- Fixed the hungry chest and multiblock parts breaking with glass particles.
- Fixed the flux scrubber item lying on its side. (#758, #759)
- Fixed the recharge pedestal beam going the wrong way. (#772)
- Fixed vis crystals not lighting up the blocks around them with Sodium or Embeddium. (#594)
- Fixed tainted areas and warp mist making it easier to see through flux goo, Blindness and Darkness.
- Fixed the wand focus drawing behind water and clouds with shaders. (#753)
- Fixed Rift tunnels ending in a 1 by 1 hole you could not walk out of. (#824)
- Fixed the glow of flux rifts not showing through walls with goggles.
- Fixed dyed robes not showing their color when you wear them. (#654)
- Fixed the arcane grappler model. (#642)
- Fixed the automated crossbow floating above the ground. (#643, #800)
- Fixed golem press part icons being cut off. (#760)
- Fixed the arcane bore hiding its tool while it digs. (#726)
