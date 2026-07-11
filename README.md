# Potion Belt

**Potion Belt is a community-focused Minecraft mod created by The Steel Soul.**

This project was made for the Minecraft modding community. If you enjoy the idea and want to help develop, improve, fix, translate, balance, or expand the mod, feel free to grab the code and contribute.

Potion Belt was inspired by the quality, attention to detail, and community-driven spirit of Iron's Spells 'n Spellbooks. The goal is not to reinvent Minecraft's potion system, but to make alchemy more practical, rewarding, and enjoyable while keeping the experience as vanilla-friendly as possible.

Ideas, pull requests, bug reports, translations, compatibility improvements, and new alchemy mechanics are always welcome.

---

## About Potion Belt

Potion Belt is a NeoForge mod for Minecraft Java 1.21.1 that introduces wearable alchemy belts designed to make potions easier and more practical to use during exploration, combat, and everyday gameplay.

The mod adds three Curios-compatible potion belts, an Advanced Alchemy Bench, five configurable quick-use keys, and a server-authoritative potion storage and consumption system.

The main idea is simple:

**Potions should be useful without forcing players to fill their entire hotbar with bottles.**

---

## Requirements

* Minecraft Java 1.21.1
* NeoForge 21.1.235 or newer in the 21.1 line
* Java 21
* Curios API 9.5.1+1.21.1

Currently, only Minecraft **1.21.1** is supported.

---

## Alchemy Belts

Potion Belt introduces three tiers of wearable belts:

* **Alchemist's Belt** — stores up to 3 potions.
* **Master Alchemist's Belt** — stores up to 4 potions.
* **Grandmaster Alchemist's Belt** — stores up to 5 potions.

Belts are equipped in the Curios `belt` slot.

Each potion slot is linked to a configurable quick-use key, allowing players to drink stored potions without moving them into the hotbar.

---

## Using the Belt

Place your potion belt inside the **Advanced Alchemy Bench**.

The bench allows you to configure the potions stored in each available belt slot.

Insert one potion into an enabled numbered slot. Changes are immediately written to the belt's internal data component.

Equip the configured belt in your Curios `belt` slot.

The default potion keys are:

* `Z`
* `X`
* `C`
* `V`
* `B`

All keys can be changed in Minecraft's **Controls** menu.

Pressing the corresponding key starts drinking the potion stored in that belt slot.

Once the drinking animation and use duration are completed, the potion effect is applied and an empty glass bottle is returned to the player.

---

## Server-Authoritative Potion System

Potion Belt was designed with multiplayer and dedicated servers in mind.

The client never decides which potion is consumed.

When a quick-use key is pressed, the client sends only the requested belt slot index.

The server then:

1. Finds the equipped potion belt.
2. Validates the belt tier.
3. Checks whether the requested slot exists.
4. Validates the stored potion.
5. Checks the activation cooldown.
6. Starts the potion use timer.
7. Revalidates the belt and potion when the timer completes.
8. Applies the potion effects.
9. Consumes the potion.
10. Returns a glass bottle.

This prevents the client from directly requesting potion effects and keeps belt usage authoritative on the server.

---

## Modded Potion Compatibility

Other mods can add compatible drinkable items using the following item tag:

`potionbelt:belt_potions`

Vanilla `minecraft:potion` is included by default.

The following items are intentionally excluded by default:

* Splash Potions
* Lingering Potions
* Milk
* Honey
* Food
* Empty Bottles

The goal is to keep the belt focused specifically on **drinkable alchemy items**.

Mod developers can use the item tag to make their own potion-like items compatible with Potion Belt.

---

## Configuration

Potion Belt includes common and client configuration options.

### Common Configuration

Server and gameplay configuration includes:

* Particle behavior
* Potion duration multiplier
* Tag-based modded potion support
* Belt activation cooldown
* Potion use while sprinting
* Potion use during combat

### Client Configuration

Client-side configuration includes:

* HUD visibility
* HUD side
* HUD scale
* Quick-use key labels
* Empty belt slots
* Local particle count

---

## Development

Potion Belt is open to community contributions.

If you want to experiment with the code, fix bugs, improve compatibility, create integrations, or develop new vanilla-friendly alchemy mechanics, feel free to work with the project.

Set `JAVA_HOME` to **JDK 21**.

Available Gradle tasks:

```bash
./gradlew runClient
./gradlew runServer
./gradlew runData
./gradlew test
./gradlew build
```

---

## Technical Architecture

Potion Belt uses an immutable `BeltContents` custom data component.

The component provides disk and network codecs and defensively copies every `ItemStack`.

Belt capacity is determined exclusively by `BeltTier`.

Serialized data is never trusted to define belt capacity.

`UseBeltPotionPayload` contains only one byte representing the requested potion slot index.

Server-side potion usage is managed by `BeltUseManager`, which owns active use state, timers, validation, and completion checks.

`BeltFinder` is the only Curios inventory lookup boundary used by the belt system.

The project is organized into the following packages:

* `belt`
* `block`
* `menu`
* `network`
* `client`
* `config`
* `registry`

Enchantments in Minecraft 1.21.1 are data-driven and should not be registered as Java objects.

---

## Adding a New Belt Tier

To introduce a new potion belt tier:

1. Extend `BeltTier`.
2. Register a new `AbstractPotionBeltItem`.
3. Add the appropriate Curios tags.
4. Add Potion Belt item tags.
5. Create item models.
6. Add crafting recipes.
7. Add translations.

Belt capacity must always come from the registered `BeltTier`.

---

## Known Limitations

Potion Belt is still under active development.

The current development snapshot does not yet include:

* Magic Gulp duration hook
* Belt body renderer
* Complete HUD overlay
* Component-preserving upgrade serializer
* Full GameTest suite

The current server timer preserves belt contents when potion usage is cancelled or the belt is removed.

However, the system does not currently render a temporary potion in the player's hand while drinking from the belt.

These systems are planned for future development and must be completed before a stable production release.

---

## Contributing

Potion Belt exists for the Minecraft modding community.

If you want to help, you can contribute through:

* Bug fixes
* Performance improvements
* Code reviews
* Mod compatibility
* Translations
* Pixel art
* Animations
* Balancing
* Documentation
* New vanilla-friendly alchemy mechanics

Feel free to explore the code, experiment, and submit improvements.

The goal is to build a polished potion system together with the community while keeping Potion Belt simple, useful, and faithful to Minecraft's gameplay philosophy.

---

## Credits

**Potion Belt was created and developed by The Steel Soul.**

Inspired by the quality, attention to detail, and community-driven spirit of Iron's Spells 'n Spellbooks and the wider Minecraft modding community.

Built using NeoForge and Curios.

Temporary pixel-art assets are original AI-assisted project assets.

---

**Created by The Steel Soul.**
