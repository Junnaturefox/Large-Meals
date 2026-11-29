# Large Meals

A **Farmer's Delight** addon that adds new and creative recipes to the game.

This is a maintained 1.21.1 / NeoForge build: the issues open against the parent
repository are fixed here — see [CHANGELOG.md](CHANGELOG.md) for what changed and why.

| | |
|---|---|
| Minecraft | 1.21.1 |
| Loader | NeoForge 21.1.219 or newer |
| Requires | Farmer's Delight **1.3.x** (`[1.3,2)`, enforced) |
| Side | Client and server |
| Download | [Releases](https://github.com/Junnaturefox/Large-Meals/releases) |

Farmer's Delight 1.2.x will not load with this build. The plate under each placeable
feast is drawn with tray textures that Farmer's Delight removed in 1.3, so the
dependency is a hard one rather than a recommendation.

## What it adds

- **Soups and stews** — Pufferfish Broth, Potato Soup, Red Soup, Tomato Egg Soup
- **Plated meals** — Cod Deluxe, Hearty Lunch, Chicken Curry, Pasta with Mushroom Sauce
- **Feasts** — Omurice, Mushroom Pot Pie, Roasted Rack of Mutton. Place one, then
  right-click it holding a bowl to take a serving
- **Sweets** — Sweet Berry Custard, Rice Pudding
- **Mutton racks** — kill a sheep with a knife to get a rack (already cooked if it
  died while on fire), cook it in a furnace, smoker or campfire, then carve it on a
  cutting board for mutton chops
- **Advancement** — *Sheep Butcher*

Most dishes are made in Farmer's Delight's cooking pot and appear in the recipe book
under *Meals*.

## Building

JDK 21 and the bundled Gradle wrapper:

```bash
./gradlew build      # -> build/libs/large_meals-*.jar
./gradlew runData    # regenerate src/generated/resources
```

## Credits

- **FoundWiz** — original mod (Forge 1.20.1), code and art
- **jamb** — art and support
- **KreloX** — 1.21.1 NeoForge port
- **vectorwing** — Farmer's Delight; the bundled tray and bone textures are its
  MIT-licensed art
- Vietnamese translation by FoundWiz; Simplified Chinese contributed by
  FEIying-dream in [#3](https://github.com/KreloX/Large-Meals/issues/3)

## License

MIT, as declared in [`gradle.properties`](gradle.properties). The 1.20.1 original
declares All Rights Reserved.
