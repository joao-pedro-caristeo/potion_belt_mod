# Potion Belt

Potion Belt is a NeoForge mod for Minecraft Java 1.21.1 that adds three Curios-compatible alchemy belts, an Advanced Alchemy Bench, five configurable quick-use keys, and server-authoritative potion storage and consumption.

## Requirements

- Minecraft Java 1.21.1
- NeoForge 21.1.235 or newer in the 21.1 line
- Java 21
- Curios API 9.5.1+1.21.1

Only 1.21.1 is supported. The project is licensed **All Rights Reserved**.

## Features and use

The Alchemist's, Master Alchemist's, and Grandmaster Alchemist's belts hold 3, 4, and 5 drinkable potions respectively. Equip one in Curios' `belt` slot. Place a belt in the Advanced Alchemy Bench and insert one-unit potions in the enabled numbered slots; edits are written to the belt's data component immediately.

The default quick-use keys are Z, X, C, V, and B. They can be changed under Controls. A request sends only its slot number; the dedicated server finds the equipped belt, validates its tier and potion, enforces cooldown, waits the potion's use duration, revalidates the same belt and contents, applies the potion, and returns a glass bottle.

Other mods can opt in drinkable items with the `potionbelt:belt_potions` item tag. Vanilla `minecraft:potion` is included; splash, lingering, milk, honey, food, and bottles are excluded by default.

Common configuration controls particles, duration multiplier, tag-based modded potions, activation cooldown, sprinting, and combat policy. Client configuration contains HUD visibility, side, scale, key labels, empty slots, and local particle count.

## Development

Set `JAVA_HOME` to JDK 21, then run:

```bash
./gradlew runClient
./gradlew runServer
./gradlew runData
./gradlew test
./gradlew build
```

The immutable `BeltContents` custom data component uses disk and network codecs and defensively copies every `ItemStack`. Capacity comes from `BeltTier`, never serialized data. `UseBeltPotionPayload` contains one byte (the requested index), while `BeltUseManager` owns server state and completion checks. `BeltFinder` is the only Curios inventory lookup boundary. Add a tier by extending `BeltTier`, registering an `AbstractPotionBeltItem`, adding Curios/mod tags, models, recipes, and translations.

Code is separated into `belt`, `block`, `menu`, `network`, `client`, `config`, and `registry` packages. Enchantments in 1.21.1 are data-driven and should not be registered as Java objects.

## Known limitations

This development snapshot does not yet include the Magic Gulp duration hook, belt body renderer, complete HUD overlay, component-preserving upgrade serializer, or full GameTest suite. The current server timer preserves belt contents on cancellation/removal but does not render a temporary potion in the player's hand. These items must be completed before a production release.

## Credits

Developed for the Potion Belt project using NeoForge and Curios. Temporary pixel-art assets are original AI-assisted project assets.
