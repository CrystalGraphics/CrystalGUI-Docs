# CrystalGUI's guides

**Learn to make interfaces that people stop to look at, starting from your very first line of CSS.**

[CrystalGUI](https://github.com/CrystalGraphics/CrystalGUI) is a complete UI platform for Java. At its heart is the same kind of
engine that a browser has, so you decide how things look with CSS and draw pictures with SVG, as you would for a web page. Then
its own effects go further. **These guides teach you both from nothing,** in around 200 pages, with a picture or a clip of nearly
everything, drawn by CrystalGUI itself.

You need to know a little Java, and the guides teach you the rest. **New to all of this? Start with
[Introduction to CSS](css/introduction/README.md).**

<table>
<tr>
<td width="50%" valign="top">

### [CSS: how everything looks and moves](css/README.md)

Your Java says what's in your app. CSS turns it into something people want to click.

<a href="css/README.md"><img src="images/css/animations/guides/06-cards/opening.avif" alt="A game of owl cards on a green table. They tilt towards the pointer, and a new hand is dealt from the pile"></a>

</td>
<td width="50%" valign="top">

### [SVG: pictures you write](svg/README.md)

Icons, charts and maps that are sharp at any size, where every shape can move, glow and be clicked.

<a href="svg/README.md"><img src="images/svg/core/14-masks/finished.avif" alt="An explorer's map drawn as an SVG. An island appears from under blank paper wherever somebody walks, and a guide asks where to go next"></a>

</td>
</tr>
</table>

---

## Where to start

**[Introduction to CSS](css/introduction/README.md) is the place to begin.** You take a quest that's only plain text, and turn it
into a finished panel, one small step at a time:

<table>
<tr>
<td width="50%" valign="top"><b>Where you start</b><br><br><img src="images/css/introduction/01-introduction-to-css/before-css.avif" alt="A quest as plain text in the corner of an empty window"></td>
<td width="50%" valign="top"><b>Where you end up</b><br><br><img src="images/css/introduction/01-introduction-to-css/after-css.avif" alt="The same quest as a finished panel, with a gold border, a reward and a button"></td>
</tr>
</table>

**The lessons are Minecraft mods.** The CSS and SVG in them work the same in any Java program that CrystalGUI runs in. You'll need CrystalGUI in your mod first, and
[the setup guide](https://github.com/CrystalGraphics/CrystalGUI/blob/master/dev-docs/CGUI_SETUP.md) takes you through that.

The first SVG guides carry on from that same panel. If you know what you're after, go straight to the row you need:

| | [**CSS**](css/README.md) | [**SVG**](svg/README.md) |
|---|---|---|
| **Start from nothing** | [Turn plain text into a finished quest panel](css/introduction/README.md) | [Draw a potion, until it bubbles](svg/introduction/01-introduction-to-svg.md) |
| **Understand each idea** | [Lessons on CSS](css/core/README.md), and [on animation](css/animations/README.md) | [Lessons](svg/core/README.md) that go from icons to holograms |
| **Make one thing you need** | [Things that move](css/animations/README.md#make-something-for-your-app), such as buttons and loading rings, and [looks](css/styling), such as glass | [Sets of icons to draw](svg/README.md#draw-something-you-need-today) |
| **Look something up** | [The map of CSS](css/MAP.md), with every property from A to Z | [Every shape and property](svg/README.md#look-something-up), and a [cheat sheet](svg/reference/cheat-sheet.md) |

**You know CSS from the web already?** Nearly all of it works the same here.
[A few things start out differently](css/README.md#you-know-css-already), such as a flexbox, which is a column until you make it a
row, and [a few values are missing](css/reference/web-compatibility.md).

---

## What you'll be able to make

- **[Buttons that feel right](css/animations/guides/01-buttons.md).** Keys that go down, arrows that nudge, and one you have to hold.
- **[Real glass](css/styling/frosted-glass.md).** It blurs what's behind it, bends it at the edges and catches the light.
- **[Titles with depth](css/reference/text/effects.md).** Photoshop's strokes, glows and bevels, straight from CSS, and letters on
  fire with a small shader.
- **[A potion that bubbles](svg/introduction/01-introduction-to-svg.md).** You draw it one shape at a time, then bring it to life.
- **[A whole game HUD](css/animations/guides/09-game-hud.md).** Health bars, a cooldown, damage numbers and loot.

---

## What the lessons are like

Every one is like having a patient friend beside you:

- **You make something real,** such as a quest panel, a potion that glows or a ring that fills up
- **You know why before you know how.** Each step starts with what's missing, then adds one small piece.
- **You see it work straight away.** The steps show you what you should see, and what to check if you don't.
- **You try it on your own at the end,** and the answer is there if you want it

The mods that go with them are in **[examples](examples)**, as whole projects that you can open and run.

**Found a mistake?** [Tell us about it](https://github.com/CrystalGraphics/CrystalGUI-Docs/issues), with a link to the page.

---

## License

The guides and their examples are part of CrystalGUI, and have the same license: the [LGPL-3.0-or-later](COPYING.LESSER), which
builds on the [GPL-3.0](COPYING). You're free to use what you learn, and what you make, in projects with any license.
