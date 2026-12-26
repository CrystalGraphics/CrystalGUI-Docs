# Port Arden Transit, a live map

A harbour city at night, and every train on its five lines. Point at a line, and the rest of the city goes quiet. Press a station, and the
map comes in close with the next trains from it. **The city isn't real,** and neither are its timetables.

| To see how | Open |
|---|---|
| each line is a path with round corners | `path` in [Line.java](src/main/java/com/example/portarden/Line.java), which rounds off the corners it's given |
| a train follows every bend | `.train` in [map.css](src/main/resources/assets/portarden/ui/styles/map.css): it's one dash of its line, and [MapPage.java](src/main/java/com/example/portarden/MapPage.java) slides it along |
| a train slows down into a station | `distanceAt` in [Line.java](src/main/java/com/example/portarden/Line.java) |
| pointing at one line dims the others | the `:has(…:hover)` rules in [map.css](src/main/resources/assets/portarden/ui/styles/map.css) |
| the map comes closer | `open` in [MapPage.java](src/main/java/com/example/portarden/MapPage.java): `zoomTo` a shape that nobody sees |
| the minutes count down | [Times.java](src/main/java/com/example/portarden/Times.java) |

You can also drag the map, and zoom it with the mouse wheel.

## Use your own city

Everything on the map is in [City.java](src/main/java/com/example/portarden/City.java): each line has its corners, then its stations and where
they are. Change those, and the trains, the names and the timetables all follow.

## Before you run it

**It needs a newer version of CrystalGUI than 0.0.1**, the latest public one. This project uses 0.0.1, so it won't compile yet. When a
newer version is out, change `0.0.1` to that version in `build.gradle.kts`, and in both places in
`src/main/resources/META-INF/mods.toml`. The project is for Forge on Minecraft 1.20.1, and needs Java 17 or newer to run Gradle.

The Java compiles against CrystalGUI's current code, and the app has been opened to take its pictures. This folder hasn't been
built or run as a project of its own.

The font is [Instrument Sans](https://github.com/Instrument/instrument-sans), under the SIL Open Font License.
