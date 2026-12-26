# Verso, a book of poems from everywhere

Five poems, each in its own language and laid out its own way: Emily Dickinson, Matsuo Bashō, al-Mutanabbi, Guillaume Apollinaire and Li Bai.
Turn the page, ask what it says in English, or press a letter to see how clean its edges are up close.

| To see how | Open |
|---|---|
| every poem has its own colours and type | the `.on-` rules, then each poem's own, in [book.css](src/main/resources/assets/verso/ui/styles/book.css) |
| Arabic joins up and runs from right to left | nothing: it's ordinary text, in [Poem.java](src/main/java/com/example/verso/Poem.java) |
| Bashō's characters run down the page | `columns` in [Poem.java](src/main/java/com/example/verso/Poem.java). Text in CrystalGUI only runs across, so each character is an element of its own |
| Apollinaire's letters fall like rain | `rain` in the same file, and `.drop` in the stylesheet |
| the words arrive one after another | `--turn`, which each piece has, in `@starting-style` and the transitions above it |
| the page turns | `@keyframes turn`, on the view transition that [BookPage.java](src/main/java/com/example/verso/BookPage.java) starts |

## Add a poem of your own

Add a `Poem` to `BOOK` in [Poem.java](src/main/java/com/example/verso/Poem.java), and give it a colour and a font in
[book.css](src/main/resources/assets/verso/ui/styles/book.css). Two of the fonts here have been cut down to the characters their poem uses, so
get the whole font for a new one.

## Before you run it

**It needs a newer version of CrystalGUI than 0.0.1**, the latest public one. This project uses 0.0.1, so it won't compile yet. When a
newer version is out, change `0.0.1` to that version in `build.gradle.kts`, and in both places in
`src/main/resources/META-INF/mods.toml`. The project is for Forge on Minecraft 1.20.1, and needs Java 17 or newer to run Gradle.

The Java compiles against CrystalGUI's current code, and the app has been opened to take its pictures. This folder hasn't been
built or run as a project of its own.

## The poems and the fonts

All five poems are old enough to belong to everybody. The English in this book was written for it.

The fonts are all under the SIL Open Font License: [EB Garamond](https://github.com/octaviopardo/EBGaramond12), [Bodoni Moda](https://github.com/indestructible-type/Bodoni), [Shippori Mincho](https://github.com/fontdasu/ShipporiMincho), [LXGW WenKai TC](https://github.com/lxgw/LxgwWenKaiTC) and [Aref Ruqaa](https://github.com/aliftype/aref-ruqaa).
