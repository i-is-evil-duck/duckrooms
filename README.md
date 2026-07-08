# Duck Rooms

A Minecraft Forge 1.20.1 mod that adds a collection of interior building blocks themed around backrooms-style environments.

## Features

- **Wallpaper** - White, blue, and yellow variants with dirty, bloody, wet, damp, torn, weathered, noclip, and moulding versions
- **Carpets & Carpet Stairs** - Same color palette and wear variants as wallpaper
- **Roof Tiles & Roof Tile Stairs** - Stone-based tiles with dirty, bloody, wet, damp, torn, weathered, missing, and noclip versions
- **Pool Tiles & Pool Tile Stairs** - With clean, slightly dirty, and dirty variants
- **Ceiling Lights** - Light-emitting blocks in white, blue, and yellow (light level 15)
- **Baseboards** - Wooden trim blocks in white, blue, and yellow
- **Exhaust Fan** - A decorative metal block
- **Grunge Blocks** - Decorative non-collidable vine-like blocks (5 variants)

## Special Blocks

- **NoClip Blocks** - Wallpaper, carpet, and roof tile variants with no collision (pass-through)
- **CeilingLightBlock** - Horizontal directional block that attaches to ceilings

## Configuration

The mod provides a config option to select texture resolution:

- `textureResolution` - Choose between `x32`, `x256`, or `x512` (default: `x32`)
- Requires game restart to take full effect

The selected resolution loads a corresponding resource pack from the `resourcepacks/` directory.

## Requirements

- Minecraft 1.20.1
- Minecraft Forge 47.2.0+

## Build

```bash
./gradlew build
```

The compiled JAR will be in `build/libs/`.
