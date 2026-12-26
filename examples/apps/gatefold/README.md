# Gatefold, a music player

A wall of albums. Open one, and its cover flies to its place while its colour floods the window. There's a queue you can
reorder by hand and throw shut, and the words of a song as big as its picture. **It makes no sound:** it's here to show how
an app like this is put together.

| To see how | Open |
|---|---|
| a cover turns into its album's page | `PlayerPage.open`, and the view transitions in [player.css](src/main/resources/assets/gatefold/ui/styles/player.css) |
| the whole window changes colour | `PlayerPage.recolour`, which sets two CSS variables |
| the queue follows your hand, and shuts when it's thrown | [QueueDrawer.java](src/main/java/com/example/gatefold/QueueDrawer.java) |
| a small window becomes only the cover and its controls | the `@container` rules at the end of player.css |
| the words move with the song | [WordsView.java](src/main/java/com/example/gatefold/WordsView.java) |
| what's playing is kept apart from the screen | [Player.java](src/main/java/com/example/gatefold/Player.java) |

## Before you run it

**It needs a newer version of CrystalGUI than 0.0.1**, the latest public one. This project uses 0.0.1, so it won't compile yet. When a
newer version is out, change `0.0.1` to that version in `build.gradle.kts`, and in both places in
`src/main/resources/META-INF/mods.toml`. The project is for Forge on Minecraft 1.20.1, and needs Java 17 or newer to run Gradle.

The Java compiles against CrystalGUI's current code, and the app has been opened to take its pictures. This folder hasn't been
built or run as a project of its own.

## Where the pictures come from

The artists, albums, songs and words are made up. Every photograph and painting is CC0, or NASA's own, which is in the public domain.
*Third Time, Same Door*, *Studies for Two Oscillators* and *Loud Enough* have no picture in them. The fonts are
[Hanken Grotesk](https://github.com/marcologous/hanken-grotesk) and [Newsreader](https://github.com/productiontype/Newsreader), both under
the SIL Open Font License.

| Album | Picture | By | Licence |
|---|---|---|---|
| Sorry I Missed You | [Red Telephone](https://stocksnap.io/photo/red-telephone-3FVC73VWBH) | Negative Space | cc0 1.0 |
| Long Weekend | [Swim Pool](https://stocksnap.io/photo/swim-pool-2LNUFWCVNZ) | Timothy Meinberg | cc0 1.0 |
| Low Ground | [Nature Landscape](https://stocksnap.io/photo/nature-landscape-LYIVN7RMQP) | Lionello DelPiccolo | cc0 1.0 |
| The Far Side of the Week | [View of boulder photographed during second Apollo 17 EVA](https://images.nasa.gov/details/as17-137-20910) | JSC | NASA |
| Nocturnes for a Small Room | [Dark White](https://stocksnap.io/photo/dark-white-24AG6Z9FQB) | Quino Al | cc0 1.0 |
| Two for Tuesday | [Fruit Citrus](https://stocksnap.io/photo/fruit-citrus-0L6JP6UBUF) | Luca Bravo | cc0 1.0 |
| Undertow | [Jellyfish Blue](https://stocksnap.io/photo/jellyfish-blue-PLDPJOWBOR) | Tim Sullivan | cc0 1.0 |
| Soft Landing | [Cloud Smoke](https://stocksnap.io/photo/cloud-smoke-XQ2EJD5EF2) | Vikram Mudaliar | cc0 1.0 |
| One Red Light & Nobody Home | [Chimney Smoke](https://stocksnap.io/photo/chimney-smoke-A5VK627AOK) | Pawel Kadysz | cc0 1.0 |
| Every Summer Since | [Ocean Wave](https://stocksnap.io/photo/ocean-wave-VFAMQON3ZP) | Altered Reality | cc0 1.0 |
| Wire Drawing | [Neon Lights](https://stocksnap.io/photo/neon-lights-05JCAOWT0B) | Bob Richards | cc0 1.0 |
| Sang til vannet, and look C | [Knölsvan i Magle våtmark.jpg](https://commons.wikimedia.org/wiki/File:Kn%C3%B6lsvan_i_Magle_v%C3%A5tmark.jpg) | David Castor | CC0 |
| The Long Way | [Winding road through golden hills.jpg](https://commons.wikimedia.org/wiki/File:Winding_road_through_golden_hills.jpg) | Sasha | CC0 |
| Suspension | [Views of Golden Gate Bridge on a foggy day DSF3148.jpg](https://commons.wikimedia.org/wiki/File:Views_of_Golden_Gate_Bridge_on_a_foggy_day_DSF3148.jpg) | Levi Meir Clancy | CC0 |
| Second Encore | [Curtain-939464.jpg](https://commons.wikimedia.org/wiki/File:Curtain-939464.jpg) | tommybuddy | CC0 |
| Upstairs Neighbours | [House Interior with spiral stairs.jpg](https://commons.wikimedia.org/wiki/File:House_Interior_with_spiral_stairs.jpg) | C.M.B. | CC0 |
| Da Capo | [Spiral staircase (Unsplash).jpg](https://commons.wikimedia.org/wiki/File:Spiral_staircase_(Unsplash).jpg) | chuttersnap chuttersnap | CC0 |
| Concrete Mercy | [Brutalist architecture, Ashford, Kent.jpg](https://commons.wikimedia.org/wiki/File:Brutalist_architecture,_Ashford,_Kent.jpg) | JOHN K THORNE | CC0 |
| Snow Line | [Darjeeling. Kinchinjunga and the Snows from Kutcherry Hill](https://clevelandart.org/art/2018.216) | Photoglob Co. (Zurich, active c. 1890–1910) | CC0 |
| Don't Wait Up | [Vintage Car](https://stocksnap.io/photo/vintage-car-8GOX2SVCC3) | Karla Alexander | cc0 1.0 |
| Tides, ii | [Ocean Wave](https://stocksnap.io/photo/ocean-wave-YW8PAEX9T4) | Altered Reality | cc0 1.0 |
| The Yellow Room | [Portrait of Dora Wheeler 1882–83](https://clevelandart.org/art/1921.1239) | William Merritt Chase (American, 1849–1916) | CC0 |
| Gentlemen, Please | [Portrait of a Man c. 1510s](https://clevelandart.org/art/1940.539) | Bartolomeo Veneto (Italian, 1531) | CC0 |
| Good Posture | [Portrait of a Woman c. 1540](https://clevelandart.org/art/1942.48) | Corneille de Lyon (Netherlandish, 1500/10–1574) | CC0 |
| Truckstop Gold | [Vintage Car](https://stocksnap.io/photo/vintage-car-R85MNGP6WM) | LoboStudio Hamburg | cc0 1.0 |
| Rent Day | [Portrait of a Man c. 1450](https://clevelandart.org/art/1916.811) | unknown | CC0 |
