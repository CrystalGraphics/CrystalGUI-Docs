# Afterglow, a photo editor

An ordinary photo of a parked car, and the light you put into it. Night falls, a neon sign flickers on, and its colour lands on the
wall, the bricks, the hydrant and the car. Drag one slider, and all of it changes. **Every layer is CSS over the same photo**, so
turn one off to see what it did.

| To see how | Open |
|---|---|
| a photo is lit by a colour that isn't in it | `.light` in [editor.css](src/main/resources/assets/afterglow/ui/styles/editor.css): the photo again, multiplied by the sign's colour, behind a mask |
| the sign is made | `.paloma` in the same file: text, a thin stroke and five shadows |
| a layer changes how it mixes with the ones under it | `mix-blend-mode: var(--mode)`, which [Picture.java](src/main/java/com/example/afterglow/Picture.java) sets |
| every blend mode shows on the picture while you rest on it | [ModeList.java](src/main/java/com/example/afterglow/ModeList.java) |
| the glass takes the road's colour | `.strip`: one `backdrop-filter` |

**Press the picture** to see the photo without its layers.

## Use your own photo

The colours and blend modes work with any photo. The three masks in `textures/photo` were painted for this one, because light only looks
real when it stops at the right edges. For your own, paint where each light reaches in white on a see-through picture of the same shape.

## Before you run it

**It needs a newer version of CrystalGUI than 0.0.1**, the latest public one. This project uses 0.0.1, so it won't compile yet. When a
newer version is out, change `0.0.1` to that version in `build.gradle.kts`, and in both places in
`src/main/resources/META-INF/mods.toml`. The project is for Forge on Minecraft 1.20.1, and needs Java 17 or newer to run Gradle.

The Java compiles against CrystalGUI's current code, and the app has been opened to take its pictures. This folder hasn't been
built or run as a project of its own.

## Where the picture comes from

[Weathered yellow Volkswagen Beetle parked at night in Margarita Island, Venezuela](https://commons.wikimedia.org/wiki/File:Weathered_yellow_Volkswagen_Beetle_parked_at_night_in_Margarita_Island,_Venezuela.jpg),
by Wilfredo Rodríguez (Wilfredor), CC0. It's cropped here. The *Paloma* sign is made up.

The fonts are [Sacramento](https://github.com/google/fonts/tree/main/ofl/sacramento), [Tilt Neon](https://github.com/google/fonts/tree/main/ofl/tiltneon)
and [Instrument Sans](https://github.com/Instrument/instrument-sans), all under the SIL Open Font License.
