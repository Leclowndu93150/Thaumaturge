### Added

- Added a Christmas resource pack: loot crates become presents, the hungry chest a snowman and the infernal furnace gingerbread. It turns itself on from December 24 to 26 and can be switched off in the resource pack menu. (by Bocha9031)
- Labels can be written from a filled jar holding any amount of essentia, not only from a phial. (#689)
- The golem press can be built mirrored. It accepts chipped and damaged anvils, and gives the same anvil back. (#718)
- The Hoe of Growth also grows nether wart, mana pods and similar plants that ignore bone meal. (#809)
- Added the Elemental Strike spell part.
- Added chiseled silverwood planks. (#739)
- Ethereal blooms can be planted in flower pots. (#684)
- Plan picks its shape and its block type separately. (#707)
- Added config options to turn off the Magical Forest, the Magical Forest Caves, natural Tainted Lands and labyrinths. (#712)
- Added config options for what hungry nodes eat, pull and hurt.
- Added a config option to stop cultist fireballs from starting fires. (#628)
- Added a config option that allows or forbids warding machines and containers.
- Added client options to turn off the warp mist, Eldritch Guardian mist, taint fog, flux goo fog and Outer Lands fog.
- The focal manipulator says why a spell cannot be inscribed, and when the aura is dry.
- The goggles show the contents of essentia buffers and of wands on a recharge pedestal. (#635, #695)
- Jade shows mirror links, and treats the golem press, thaumatorium, infernal furnace and advanced alchemical furnace as one machine.
- Enchanted items carry aspects for their enchantments. (#784, #785)
- Added `/thaumaturge jar <aspect>` and `/thaumaturge node_jar` to give filled jars and jarred nodes.
- Complete Japanese (by twister716), Korean (by 2hh8899) and Chinese (by Black-Moss) translations.
- The hungry chest counts as a wooden chest for other mods, and salis mundus as a dust. (by Black-Moss)

### Changed

- Vanilla armor trims no longer fit Thaumaturge armor, where they looked broken. Arcane and occult trims fit all of it. Trims you already applied stay. (#644)
- Corrected recipes that did not match the original mod: the golem fetter needs a block of redstone instead of a beacon, elemental tools, the morphic resonator, the vis generator and the verdant charm need rare earth, the stabilizer needs redstone inlay, the void smelter is built from a basic smelter, and sanity soap is made from a flesh block.
- Metal clusters can be made from both raw metal and ore.
- Transmuting iron and gold nuggets costs more metallum, because it could be used to duplicate ingots. (#795)
- Amplify, Extend, Quicken, Fan and Scatter no longer stack in one spell. Foci made before this update keep working and skip the extra parts. (#714, #715)
- Quicken is worth using, Imbue costs less complexity, and complex spells cool down longer. (#717)
- Copies of the same spell share their base damage, and spell knockback no longer adds up. (#645)
- Frost spells respect armor. (#646)
- Spells pass through grass, flowers and other plants they do nothing to. (#765)
- Area spells fill outward from the target when they reach their block limit.
- Break and Ward spells are free in creative mode.
- Items made from a choice of ingredients take the aspects of the cheapest one, so aspects no longer change between launches. (by PrecociouslyDigital)
- Brainy zombies no longer spawn on mushroom islands or in the deep dark. (by kd8lvt)
- Thaumium fortress armor looks bulkier and gives more armor and toughness with each worn piece. (#747)
- Fortress armor protects mobs too. (#737)
- Tainted Lands are calmer: rifts no longer open right away, flux goo is used up, and taint only spreads from fed seeds.
- Ethereal blooms protect the whole height of a biome column.
- Pechs sell the vis amulet, apprentice ring, totem of undying, compass and spectral arrows.
- Firebats drop gunpowder unless they were summoned. (#583)
- Turrets and arcane bores drop more with Looting.
- Sugar cane grows in Magical Forests and Tainted Lands.
- Eldritch eyes go on the side of the obelisk you click. (#770)
- Emptying an empty jar or alembic makes no sound. (#773)

### Models and Textures

- New smelter and metal block textures. (by Bocha9031)
- New bellows model and texture. (by Bocha9031)

### Fixed

#### Items and duplication

- Fixed combining two used primordial pearls giving both back along with a repaired one.
- Fixed compressed and reversible recipes stripping aspects from items such as ingots and storage blocks. (#626, #657, #755)
- Fixed a recipe from another mod that returns nothing breaking every aspect.
- Fixed the arcane workbench not crafting recipes whose result changes with the ingredients. (#786)
- Fixed burrowing tools ignoring their other enchantments, statistics and ore experience. (#620, #794)
- Fixed Thaumaturge pickaxes getting less amethyst than vanilla ones. (#607)
- Fixed shift clicking fuel into the smeltery filling the wrong slot. (#662)
- Fixed the inventory scan not reaching items inside scout bags.
- Fixed a disconnect when cheating in a bookmarked aspect with JEI. (#751)
- Fixed broken thaumatoriums losing their catalyst.

#### Essentia and devices

- Fixed labelled jars taking the wrong essentia from an alembic. (#664)
- Fixed bellows ignoring redstone and not connecting to buffers. (#632, #633)
- Fixed the crucible only accepting water. (#652)
- Fixed redstone relays not updating when adjusted, and their labels sitting in the wrong place. (#777, #778, #779, #780, #781, #782)
- Fixed the golem press and tag filters treating loosely related items as the same. (#761, #762)
- Fixed the infernal furnace giving no bonus for raw tin, lead and silver. (#564)
- Fixed golems not replanting nether wart or crops on modded farmland. (#723)
- Fixed blocks placed against jars, alembics and crucibles making no sound. (#638)

#### Aura, nodes and world

- Fixed a world crash when a creeper explodes next to a Spined champion. (#811)
- Fixed water destroying aura nodes. (#801)
- Fixed nodes fading after being bullied by another node.
- Fixed empty node aspects never refilling. (#734)
- Fixed the recharge pedestal draining nodes dry for wands better than the starter one. (#743)
- Fixed vis crystals being rare in worlds taller than normal. (#587)
- Fixed casting on glass near a node starting the node jar ritual. (#697)
- Fixed Exchange and flux rifts removing warded blocks. (#750)
- Fixed labyrinths breaking with a small world border or server world size. (#719)
- Fixed monsters piling up at Outer Lands spawners between visits. (#775)
- Fixed large taintacles starving in the Outer Lands.
- Fixed rifts and flux ignoring the limit on wisps. (#793)
- Fixed crimson cultists sinking in water. (#748)

#### Wands and equipment

- Fixed spells ignoring vis in a wand held in the off hand. (#763, #764)
- Fixed spell effects starting beside the wand in third person. (#783)
- Fixed Echo repeating its own echoes. (#736)
- Fixed traveller boots speeding up elytra flight, and not stepping up from paths and farmland.

#### Research and Thaumonomicon

- Fixed aspects discovered by combining them not counting for research. (#708)
- Fixed the projectile focus only unlocking at the end of its research. (#636)
- Fixed the star staying on an entry you finished while reading it. (#637)
- Fixed the Thaumonomicon and its buttons playing the wrong sounds. (#766, #767, #768, #769)
- Fixed repeated words and the wrong essentia buffer capacity in the book. (#618, #634)
- Fixed a warning icon showing next to normal inscribing progress.

#### Effects and visuals

- Fixed the hungry chest texture being upside down. (#625)
- Fixed hungry chests and multiblock parts breaking with the wrong particles. (#624)
- Fixed the flux scrubber item lying on its side. (#757, #758)
- Fixed the recharge pedestal beam flowing the wrong way. (#771, #772)
- Fixed nitor being tiny and almost off screen in hand. (#674)
- Fixed the focal manipulator beams starting in the wrong place. (#692)
- Fixed vis crystals not lighting up the blocks around them. (#594)
- Fixed shimmerleaf and vishroom not shedding motes, and potted magical plants not glowing. (#681, #682)
- Fixed runic shields not flashing when hit. (#686)
- Fixed labelled jar items not showing their label. (#666)
- Fixed placed golem seals being flat, mirrored and hidden behind water and glass. (#670)
- Fixed tainted areas and warp mist thinning out the fog of flux goo, Blindness and Darkness.
- The infusion matrix spins slowly while idle. (#754)
