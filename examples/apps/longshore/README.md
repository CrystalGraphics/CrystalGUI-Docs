# Longshore, a commodities desk

Every price in one table, and the story of one beside it. Prices change about once a second, the table keeps its place, and one button takes
the whole desk from day to night. **All the prices are made up.** The goods, the places and the units are real.

| To see how | Open |
|---|---|
| four groups of rows share one set of columns | `.table` and `.row` in [desk.css](src/main/resources/assets/longshore/ui/styles/desk.css): a grid, and `subgrid` in every row |
| day and night are one stylesheet | `.desk` in the same file: each colour is written once, with `light-dark()` |
| a price warms when it changes, then cools | `--warm` in the same file, a variable of our own that `@property` lets it animate |
| the night comes down the page | `@keyframes dusk`, on the view transition that [DeskPage.java](src/main/java/com/example/longshore/DeskPage.java) starts |
| the chart turns into another good's | `.chart .line`: the path's `d` has a transition |
| the pointer reads a day off the chart | [Story.java](src/main/java/com/example/longshore/Story.java) and `dayAt` in [Line.java](src/main/java/com/example/longshore/Line.java) |

## Use your own prices

[Market.java](src/main/java/com/example/longshore/Market.java) has the goods and makes the sales up. Give each `Good` your own numbers in place of the
made-up ones, and call `trade` when one is sold: the row, the chart and what you hold all follow it.

## Before you run it

**It needs a newer version of CrystalGUI than 0.0.1**, the latest public one. This project uses 0.0.1, so it won't compile yet. When a
newer version is out, change `0.0.1` to that version in `build.gradle.kts`, and in both places in
`src/main/resources/META-INF/mods.toml`. The project is for Forge on Minecraft 1.20.1, and needs Java 17 or newer to run Gradle.

The Java compiles against CrystalGUI's current code, and the app has been opened to take its pictures. This folder hasn't been
built or run as a project of its own.

## The photos

All of them come from Wikimedia Commons, cropped and made smaller.

| Good | Photo | By | Licence |
|---|---|---|---|
| Coffee | [Beans (42182293175)](https://commons.wikimedia.org/wiki/File:Beans_%2842182293175%29.jpg) | Skitterphoto | CC0 |
| Cocoa | [Cocoa-1580724](https://commons.wikimedia.org/wiki/File:Cocoa-1580724.jpg) | radziomors | CC0 |
| Sugar | [Sugarcubes (more exposure than original)](https://commons.wikimedia.org/wiki/File:Sugarcubes_%28more_exposure_than_original%29.jpg) | Pallbo | public domain |
| Cotton | [Mature Cotton Boll](https://commons.wikimedia.org/wiki/File:Mature_Cotton_Boll.jpg) | Alabama Extension | CC0 |
| Orange juice | [Clementine orange](https://commons.wikimedia.org/wiki/File:Clementine_orange.jpg) | Petr Kratochvil | CC0 |
| Wheat | [Pflanzen 2010-08-06-3961](https://commons.wikimedia.org/wiki/File:Pflanzen_2010-08-06-3961.jpg) | Slick | CC0 |
| Maize | [CORN HARVEST close up of ear (48980552538)](https://commons.wikimedia.org/wiki/File:CORN_HARVEST_close_up_of_ear_%2848980552538%29.jpg) | Alabama Extension | CC0 |
| Soybeans | [09978jfCuisine Breads Fruits Baliuag Landmarks Bulacanfvf 38](https://commons.wikimedia.org/wiki/File:09978jfCuisine_Breads_Fruits_Baliuag_Landmarks_Bulacanfvf_38.jpg) | Judgefloro | CC0 |
| Rough rice | [File.nature pic](https://commons.wikimedia.org/wiki/File:File.nature_pic.jpg) | Suman.m ofc | CC0 |
| Copper | [Villedieu-Cuivre6](https://commons.wikimedia.org/wiki/File:Villedieu-Cuivre6.JPG) | Ji-Elle | public domain |
| Silver | [Argent natif 2(Norvège)](https://commons.wikimedia.org/wiki/File:Argent_natif_2%28Norv%C3%A8ge%29.jpg) | Parent Géry | public domain |
| Gold | [Pure Gold Foil (Talai Warq or Sonay Ka Warq)](https://commons.wikimedia.org/wiki/File:Pure_Gold_Foil_%28Talai_Warq_or_Sonay_Ka_Warq%29.JPG) | Miansari66 | CC0 |
| Lumber | [Bois coupé structure](https://commons.wikimedia.org/wiki/File:Bois_coup%C3%A9_structure.jpg) | Jebulon | CC0 |

The font is [Instrument Sans](https://github.com/Instrument/instrument-sans), under the SIL Open Font License.
