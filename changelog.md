## 1.2.2

- Fixed a crash when an essentia reservoir reaches 500 essentia, which also stopped the world from loading. Worlds stuck on this crash open again, with nothing lost.
- Fixed magic mirrors not linking or sending thrown items when the other mirror is far away. (#845)
- Aura nodes are brighter, and you can now faintly see them without goggles.
- For addon makers: custom wands and focus pouches, golem names, crimson portal and ritual events, and smelter capacity and bonus essentia through data packs.

## 1.2.1

- Fixed a crash on startup with other mods that also change lecterns. (#834)

## 1.2.0

### Added

- Added a Christmas resource pack: loot crates look like presents, the hungry chest like a snowman and the infernal furnace like gingerbread. It turns on by itself from December 24 to 26, and you can turn it off in the resource pack menu. By Bocha.
- Added the Light spell part. It leaves a small flame that lights up the area, or makes a creature glow. (#822)
- Added the Elemental Strike spell part. Pick an aspect and it hits a single target with it.
- The Plan spell part has separate settings for its shape and for which blocks it picks. (#707)
- The focal manipulator tells you why a spell can't be inscribed, and when it's waiting because the aura ran dry.
- The Ward focus can protect machines and containers. You can turn this off in the config.
- You can write a label with a filled jar, not only with a phial. (#689)
- The golem press can be built mirrored, and with a chipped or damaged anvil. You get the same anvil back when you break it. (#718)
- The Hoe of Growth works on nether wart and mana pods. (#809)
- Ethereal blooms can go in flower pots. (#684)
- Added chiseled silverwood planks, by Bocha. (#739)
- Enchanted items have aspects from their enchantments. (#784)
- Items made in a stonecutter or a smithing table have aspects from what they are made of.
- The goggles show what's inside essentia buffers, and the vis of a wand on a recharge pedestal. (#635, #695)
- Jade shows where a magic mirror leads, and shows the golem press, thaumatorium, infernal furnace and advanced alchemical furnace as one machine.
- Added config options to turn off the Magical Forest, its caves, natural Tainted Lands and labyrinths. (#712)
- Added config options for whether hungry nodes eat blocks, eat items and mobs, pull players or hurt players, and how far they reach.
- Added a config option to stop cultist fireballs from starting fires. (#628)
- Added client options to turn off each fog: warp mist, Eldritch Guardian mist, tainted areas, Tainted Lands water, flux goo and the Outer Lands.
- Added `/thaumaturge jar <aspect>` to give a filled jar and `/thaumaturge node_jar` to give a node in a jar.
- The hungry chest counts as a wooden chest in recipes and for other mods, by Black_Moss.
- Full Japanese translation by Twister716, full Korean translation by Eisus, and updated Simplified and Traditional Chinese translations by Black_Moss.
- Added Greatwood and Silverwood shelves. (#565)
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

- Amplify, Extend, Quicken, Fan and Scatter no longer stack with themselves in a spell. Foci you already made still work, the extra parts just do nothing. (#714, #715)
- Quicken cuts the cooldown much more, Imbue is cheaper, and complex spells cool down faster. (#717)
- Splitting a spell no longer multiplies its base damage, and knockback from several hits no longer adds up. (#645)
- Frost spells respect armor. (#646)
- Spells fly through grass, flowers and other plants instead of stopping on them. (#765)
- Break and Ward spells cost nothing in creative.
- Spells that change a big area start with the blocks closest to your target.
- Vanilla armor trims can't be put on Thaumaturge armor anymore, because they looked broken. Arcane and occult trims fit all of it. Trims you already have stay.
- Thaumium fortress armor gets bulkier with every piece you wear, and every piece adds more armor and toughness. (#747)
- Thaumium fortress armor also protects mobs that wear it.
- Fixed several recipes. The golem fetter uses a block of redstone instead of a beacon. Elemental tools, the morphic resonator, the vis generator and the Verdant Heart Charm use rare earth. The stabilizer uses redstone inlay, the void metal essentia smeltery starts from a basic one, and sanity soap is made from a block of flesh.
- Metal clusters can be made from both ore blocks and raw metal.
- Turning iron and gold nuggets into more nuggets costs more, because you could use it to duplicate ingots.
- If a recipe accepts several items, the result gets its aspects from the cheapest one. Before, it depended on which one the game listed first and could change between restarts. By PrecociouslyDigital.
- Tainted Lands are calmer: flux rifts don't open right away anymore, flux goo gets used up, and taint only spreads from seeds that have flux to feed on.
- Ethereal blooms protect their area at every height, not only around the flower.
- Brainy zombies don't spawn on mushroom islands or in the deep dark anymore, by kd8lvt.
- Pechs can sell the Amulet of Vis, the apprentice's ring, totems of undying, compasses and spectral arrows.
- Firebats drop gunpowder, unless they were summoned. (#583)
- Automated crossbows and arcane bores drop more when killed with Looting.
- Sugar cane grows in Magical Forests and Tainted Lands.
- Eldritch eyes go on the side of the obelisk you click. (#770)
- Emptying a jar or alembic that's already empty makes no sound. (#773)
- The infusion matrix slowly spins while it's idle.
- Salis mundus only builds a multiblock when you click one of its blocks.
- The Spellbat research no longer needs a scan of a normal bat, only of a firebat.
- Magic particles from salis mundus and smoke puffs use less network traffic.
- The essentia reservoir holds 1000 essentia, as much as four jars. (#821)
- The mod is called 神秘使 in Simplified Chinese, by Black_Moss.
- Aura nodes can sit in water. Hungry nodes still can not. (#571)
- Once you have scanned water, the Thaumometer looks through it at what is underneath. (#584)
- Aspect names in tooltips also say what they mean, like Aer (Air). You can turn this off in the client options. (#729)
- The Everfull Urn gives 25 mB of water per tick instead of 5, for the same vis per second. (#746)
- Fortress armor also protects against frost and lightning, half as much as against fire. (#728)
- Cast on yourself, the Air spell part throws you where you look. It only works once until you touch the ground. (#613)
- When a Vinculum stun ends, the target can't be stunned again for 5 seconds. (#738)
- Void metal tools and the Primal Crusher mine faster than netherite. (#563)
- The labyrinth options have their own section in the server config. They were under "seasonal" by mistake, so set yours again if you changed them.

### Models and Textures

- New essentia smeltery textures and new brass, thaumium and void metal block textures, by Bocha.
- New bellows texture, by Bocha.
- Removed stray pixels on wand caps, the primal crusher and the occult trim template. (#677)
- New models for the two essentia transfusers: a nozzle for filling and a wide collector for emptying. Their windows take the color of the essentia going through. They also had each other's model before, found by ItsLumine.
- New model and icon for the arcane bore.
- New model for the Mnemonic Matrix.
- New models and icons for the automated crossbow and the advanced one. The bowstring snaps when they shoot and gets pulled back, and you can see an arrow on top while they have ammo.
- You can see the brain inside the jar of the advanced automated crossbow.
- New look for the Apprentice's armor, worn and in the inventory.
- New 3D model for the Void Thaumaturge armor, by ordeaux. (#573)
- Arcane and occult trims sit right on Void Thaumaturge armor now, and it shows its trim in the inventory too.
- The arcane bore looks straight ahead when it is switched on and has nothing to dig.
- Brighter Fortress armor and Thaumium Shield, by ordeaux. (#574)

### Fixed

#### Crashes

- Fixed the world crashing when a creeper explodes next to a Spined champion, and then not loading anymore. (#811)
- Fixed all aspects breaking when another mod has a recipe that gives nothing, by ixDarkLorD. (#617)
- Fixed getting kicked when you cheat in a bookmarked aspect from JEI.

#### Items and crafting

- Fixed combining two used primordial pearls giving you both back plus a repaired one.
- Fixed ingots, storage blocks and other items you can craft back and forth losing their aspects. (#626, #657, #755)
- Fixed the arcane workbench refusing recipes from other mods that change their result, like backpack upgrades. (#786)
- Fixed the JEI recipe button moving crystals that were already in the arcane workbench.
- Fixed Burrowing ignoring the other enchantments on the tool, block statistics and ore experience. (#620, #794)
- Fixed Thaumaturge pickaxes getting less amethyst than vanilla ones. (#607)
- Fixed container scans with the Thaumometer skipping bags from the Scout mod.
- Fixed tools and other items getting the wrong aspects from recipes that only change them, like tool trims. (#816)
- Fixed infusion recipes from other mods and datapacks not being able to repair an item fully.

#### Essentia and devices

- Fixed shift-clicking fuel into the essentia smeltery putting it in the wrong slot. (#662)
- Fixed labelled jars taking the wrong essentia from an alembic. (#664)
- Fixed items being crafted for free in a crucible filled with something other than water. (#652)
- Fixed bellows not stopping with redstone and not connecting to essentia buffers. (#632, #633)
- Fixed the thaumatorium not dropping its catalyst when broken.
- Fixed the golem press using tools and weapons as if they were shears. Item filters that match by tag had the same problem. (#761)
- Fixed redstone relays not updating their signal when you change them, their numbers floating in the wrong place, and their torches not glowing. (#777, #779, #781)
- Fixed raw tin, lead and silver giving nothing extra in the infernal furnace. (#564)
- Fixed golems not replanting nether wart, or crops on farmland from other mods. (#723)
- Fixed blocks making no sound when you place them against jars, alembics or crucibles. (#638)

#### Aura, nodes and world

- Fixed water destroying nodes. (#801)
- Fixed nodes slowly fading after taking from another node, even on an advanced node stabilizer. (#727)
- Fixed a node never getting an aspect back once it hit zero.
- Fixed the recharge pedestal draining nodes completely with better wands. Only the basic iron capped wooden wand does that.
- Fixed vis crystals being very rare in worlds that are taller than normal. (#587)
- Fixed casting at glass near a node starting the node in a jar ritual by mistake. The ritual also can't remove wards placed by someone else anymore. (#697)
- Fixed Exchange spells and flux rifts removing warded blocks.
- Fixed labyrinths breaking on servers with a small world size.
- Fixed monsters piling up in the Outer Lands every time you come back.
- Fixed taintacles starving in the Outer Lands.
- Fixed flux rifts spawning wisps without any limit.
- Fixed crimson cultists sinking in water.

#### Wands and equipment

- Fixed spells not using the vis of a wand in your offhand. (#764)
- Fixed the wand dial showing the wrong cost with copper and silver caps, by Oculifelis.
- Fixed Echo repeating its own echoes.
- Fixed spells not coming out of the tip of the wand, in first and third person.
- Fixed Traveller's boots making elytra flight faster, and not stepping up from paths and farmland.
- Fixed spells not casting when another mod makes them free.
- Fixed Rift tunnels ending in a 1 by 1 hole you could not walk out of. (#824)

#### Research and Thaumonomicon

- Fixed research asking you to scan an aspect you already discovered by combining. (#708)
- Fixed Projectile only unlocking at the end of its research instead of when the book says so. (#636)
- Fixed the star staying on an entry you finished while reading it. (#637)
- Fixed the Thaumonomicon having no opening sound, and its category buttons sounding like a crossbow. (#766, #768)
- Fixed typos in the book, and the book saying that essentia buffers hold 8 essentia instead of 10. (#618, #634)
- Fixed research not updating anymore after thousands of scans, by Oculifelis.

#### Effects and visuals

- Fixed the hungry chest texture being upside down. (#625)
- Fixed the hungry chest and multiblock parts breaking with glass particles. (#624)
- Fixed the flux scrubber item lying on its side. (#757)
- Fixed the recharge pedestal beam going the wrong way. (#771)
- Fixed vis crystals not lighting up the blocks around them.
- Fixed tainted areas and warp mist making it easier to see through flux goo, Blindness and Darkness.
- Fixed nitor being tiny and almost off screen in your hand. (#674)
- Fixed the focal manipulator beams starting in the wrong place. (#692)
- Fixed shimmerleaf having the wrong particles, and potted magical plants having no light or particles. (#681, #682)
- Fixed runic shields not flashing when they take a hit. (#686)
- Fixed jars with a label not showing it in your inventory. (#666)
- Fixed golem seals being flat, mirrored, and hidden behind water and glass. (#670)
