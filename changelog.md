### Added

- Added a Christmas resource pack: loot crates become presents, the hungry chest a snowman and the infernal furnace gingerbread. It turns itself on from December 24 to 26 and can be switched off in the resource pack menu. (by Bocha9031)
- Labels can be written from a filled jar holding any amount of essentia, not only from a phial. (#689)
- The golem press can be built mirrored. It accepts chipped and damaged anvils, and gives the same anvil back. (#718)
- The Hoe of Growth also grows nether wart, mana pods and similar plants that ignore bone meal. (#809)
- Added chiseled silverwood planks. (#739)
- Added a config option that allows or forbids warding machines and containers.
- The focal manipulator says why a spell cannot be inscribed, and when the aura is dry.
- Jarred nodes show their aspects.
- Enchanted items carry aspects for their enchantments. (#784, #785)
- Added `/thaumaturge node_jar` to give jarred nodes.
- Complete Japanese (by twister716), Korean (by 2hh8899) and Chinese (by Black-Moss) translations.
- The hungry chest counts as a wooden chest for other mods, and salis mundus as a dust. (by Black-Moss)

### Changed

- Vanilla armor trims no longer fit Thaumaturge armor, where they looked broken. Arcane and occult trims fit all of it. Trims you already applied stay. (#644)
- Corrected recipes that did not match the original mod: the golem fetter needs a block of redstone instead of a beacon, elemental tools, the morphic resonator, the vis generator and the verdant charm need rare earth, the stabilizer needs redstone inlay, the void smelter is built from a basic smelter, and sanity soap is made from a flesh block.
- Metal clusters can be made from both raw metal and ore.
- Transmuting iron and gold nuggets costs more metallum, because it could be used to duplicate ingots. (#795)
- Curse, Vinculum, Echo, Fan and Scatter have their normal strength back after being cut too far in 1.1.1.
- Foci made before the stacking limits of 1.1.1 work again and skip the extra parts.
- Spells pass through grass, flowers and other plants they do nothing to. (#765)
- Area spells fill outward from the target when they reach their block limit.
- Break and Ward spells are free in creative mode.
- Items made from a choice of ingredients take the aspects of the cheapest one, so aspects no longer change between launches. (by PrecociouslyDigital)
- Brainy zombies no longer spawn on mushroom islands or in the deep dark. (by kd8lvt)
- Thaumium fortress armor looks bulkier and gives more armor and toughness with each worn piece. (#747)
- Fortress armor protects mobs too. (#737)
- Pechs sell the vis amulet, apprentice ring, totem of undying, compass and spectral arrows.
- Firebats drop gunpowder unless they were summoned. (#583)
- Taint seeds drop vitium crystals.
- Golems resist taint.
- Eldritch eyes go on the side of the obelisk you click. (#770)
- Emptying an empty jar or alembic makes no sound. (#773)

### Models and Textures

- New smelter and metal block textures. (by Bocha9031)
- New bellows model and texture. (by Bocha9031)
- Greatwood and magic oak crowns, and the spell table colors, have their old look back.

### Fixed

#### Items and duplication

- Fixed compressed and reversible recipes stripping aspects from items such as ingots and storage blocks. (#626, #657, #755)
- Fixed a recipe from another mod that returns nothing breaking every aspect.
- Fixed the arcane workbench not crafting recipes whose result changes with the ingredients. (#786)
- Fixed burrowing tools ignoring their other enchantments, statistics and ore experience. (#620, #794)
- Fixed Thaumaturge pickaxes getting less amethyst than vanilla ones. (#607)
- Fixed a disconnect when cheating in a bookmarked aspect with JEI. (#751)

#### Essentia and devices

- Fixed redstone relays not updating when adjusted, and their labels sitting in the wrong place. (#777, #778, #779, #780, #781, #782)
- Fixed the golem press and tag filters treating loosely related items as the same. (#761, #762)
- Fixed the golem press not using parts from storages without direct slot access.
- Fixed the infernal furnace giving no bonus for raw tin, lead and silver. (#564)
- Fixed relays and other devices keeping their old look on the client. (#799)
- Fixed blocks placed against crucibles and everfull urns making no sound. (#776)

#### Aura, nodes and world

- Fixed water destroying aura nodes. (#801)
- Fixed empty node aspects never refilling. (#734)
- Fixed the recharge pedestal draining nodes dry for wands better than the starter one. (#743)
- Fixed vis crystals being rare in worlds taller than normal. (#587)
- Fixed indirect damage removing warded blocks. (#750)
- Fixed labyrinths breaking with a small world border or server world size. (#719)
- Fixed monsters piling up at Outer Lands spawners between visits. (#775)
- Fixed rifts and flux ignoring the limit on wisps. (#793)
- Fixed crimson cultists sinking in water. (#748)

#### Wands and equipment

- Fixed spells ignoring vis in a wand held in the off hand. (#763, #764)
- Fixed spell effects starting beside the wand in third person. (#783)
- Fixed Echo multiplying itself. (#736)
- Fixed sneaking with traveller boots turning off their speed.
- Fixed the thaumostatic harness not fitting the back slot.
- Fixed dyed robes not showing their color when worn. (#654)

#### Research and Thaumonomicon

- Fixed the Thaumonomicon and its buttons playing the wrong sounds. (#766, #767, #768, #769)
- Fixed tooltips drawing behind the recipe popup. (#774)
- Fixed repeated words and the wrong essentia buffer capacity in the book. (#618, #634)
- Fixed a warning icon showing next to normal inscribing progress.

#### Effects and visuals

- Fixed the hungry chest texture being upside down. (#625)
- Fixed hungry chests and multiblock parts breaking with the wrong particles. (#624)
- Fixed the flux scrubber item lying on its side. (#757, #758)
- Fixed the recharge pedestal beam flowing the wrong way. (#771, #772)
- Vis crystals light up the blocks around them again when Sodium, Embeddium or the NeoForge light pipeline is used. (#594)
- Fixed tainted areas and warp mist thinning out the fog of flux goo, Blindness and Darkness.
- The infusion matrix spins slowly while idle. (#754)
- Fixed the wand focus drawing behind water and clouds with shaders. (#753)
- Fixed the arcane grappler model and texture. (#642)
- Fixed the automated crossbow floating above the ground. (#643, #800)
- Fixed golem press part icons being cut off. (#760)
- Fixed the arcane bore hiding its tool while digging. (#726)
