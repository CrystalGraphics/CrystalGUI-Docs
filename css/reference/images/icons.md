---
title: "CrystalGUI's icons"
description: Every icon that comes with CrystalGUI, with its picture, the name to write in icon() and what it's for.
sidebar_position: 10
kind: reference
---

# CrystalGUI's icons

<!-- remake: python tools/studio/studio.py take css/reference/images/icons -->

An **icon** is a small, simple drawing that stands for something, such as a bin for *delete*. CrystalGUI comes with
**187 icons** that your app can use, so you don't have to draw your own. They stay sharp at any size, and most of them can
be any colour you like. This page has a picture of each one, and its name.

Everything in these six pieces of UI is an icon from this page, some text and a little CSS:

<p><img src="../../../images/css/reference/images/icons/in-use.avif" alt="Six pieces of UI. Player controls: a restart arrow, a pause icon on a big gold circle, a square and a loop. A toolbar: undo, redo, cut, copy and paste in pale grey, and a red bin. Messages: a green tick by The den is built, a yellow triangle by Two wolves are hungry, and a red circle by The gate is broken. A file list: a folder, an orange cup by QuestPage.java and a blue shield by quest.css. A search box: a magnifying glass, the word wolf, Cc in gold and an X. Tabs: a star, a leaf, a bowl, a bicycle and a game controller, with the leaf gold and underlined" width="880"></p>

<details>
<summary>The CSS in these pictures</summary>

Each icon is an empty element with its own `overlay`, such as `overlay: icon("crystalgui:actions/pause")`. The rest of
the CSS is:

```css
.scene {
    display: flex;
    flex-direction: column;
    width: 220px;
    height: 120px;
    align-items: center;
    justify-content: center;
    color: #dfe3ea;
    background: #1e2126;
}

.row {
    display: flex;
    flex-direction: row;
    align-items: center;
    gap: 10px;
}

text {
    font-size: 14px;
}

.icon {
    width: 18px;
    height: 18px;
}

/* Player controls: one big round button, with its icon inside the padding */
.controls .icon { width: 22px; height: 22px; }

.controls .main {
    box-sizing: border-box;
    width: 46px;
    height: 46px;
    padding: 11px;
    border-radius: 23px;
    color: #2b2118;
    background: #ffd257;
    overlay-origin: content-box;
}

/* A toolbar, with a red bin */
.toolbar {
    padding: 8px 12px;
    border-radius: 8px;
    background: #30353e;
}

.toolbar .danger { color: #ff7a6b; }

/* Messages: the icon's colour says what kind each one is */
.list { display: flex; flex-direction: column; gap: 8px; }
.warning { color: #ffc84a; }
.error { color: #ff6b5e; }

/* A search box */
.search {
    box-sizing: border-box;
    width: 190px;
    padding: 7px 10px;
    border: 1px solid #56606f;
    border-radius: 6px;
    background: #14171b;
}

.search text { flex-grow: 1; }
.search .on { color: #ffd257; }

/* Tabs with a line under the open one */
.tab {
    box-sizing: border-box;
    width: 32px;
    height: 34px;
    padding: 4px;
    color: #8b93a1;
    overlay-origin: content-box;
    border-bottom: 2px solid transparent;
}

.tab.open {
    color: #ffd257;
    border-bottom-color: #ffd257;
}
```

</details>

---

## Use an icon

Give an empty element a size, a colour and the icon's name:

```css
.bin {
    width: 24px;
    height: 24px;
    color: tomato;
    overlay: icon("crystalgui:actions/delete");
}
```

That's an orange-red bin, `24px` wide. **A name is `crystalgui:`, then the icon's folder and its own name.** The folder says what
kind of icon it is, so it's a good place to start looking:

| Folder | What its icons say | Their colour |
|---|---|---|
| [actions](#actions) | what a button does | the element's `color`, except the ones with two pictures |
| [status](#status) | how something is | the element's `color`, except `success` |
| [files](#files) | what a file is | their own, except `text`, `font` and `config` |
| [symbols](#symbols) | what a name in code is | their own |
| [elements](#elements) | an element in the UI Builder | the element's `color` |
| [meshes](#meshes) | a 3D shape | the element's `color` |
| [panels](#panels) | a panel in an editor | the element's `color` |
| [window](#window) | a window's own buttons | the element's `color` |
| [apps](#apps) | one of CrystalGUI's apps | their own |
| [emoji](#emoji) | the emoji picker's groups | the element's `color` |

[icon()](image-values.md#icon) has everything you can write in its brackets. [Add icons](../../styling/icons.md) puts
icons on buttons, step by step, and shows how to draw your own.

---

## Change an icon's colour

**Most icons use the element's [color](../text/effects.md#color)**, so they match its text and change with it, such as
when players point at a button. Others have colours of their own, because the colours are part of what they mean. A colour
in `icon()` changes the same parts as `color`, and `monochrome` changes every part:

<p><img src="../../../images/css/reference/images/icons/icon-colours.avif" alt="Six dark cards. With color: gold, the bin is all gold, the warning triangle is gold with a white exclamation mark, and the cup of coffee is still orange. With skyblue in icon(), the bin is light blue. With skyblue and monochrome, the warning is a plain light blue triangle with no exclamation mark, and the cup is light blue" width="880"></p>

<details>
<summary>The rest of the CSS in these pictures</summary>

```css
.card {
    width: 72px;
    height: 72px;
}
```

</details>

- **The cup stays orange with `color: gold`**, because it has its own colours. `monochrome` makes it one colour.
- **Don't use `monochrome` on `status/warning`, `error` or `info`.** Their white marks become the same colour as the shape
  behind them, so you can't see them any more.
- **This is for `overlay`.** In a `background`, an icon doesn't use the element's `color`.
  [icon()](image-values.md#icon) says what to do there.

**Some icons have two pictures on this page.** The first is how they look in a light theme, and the second is in a dark
one. You write the same name for both, and CrystalGUI chooses.

---

## actions

**What a button does.** Use these on buttons and in menus. They all use the element's `color`, except the ones with two pictures.

### Files and editing

| &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Icon&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; | Name | What it looks like | Use it to |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/actions-add.avif" alt="A plus sign" width="48"> | `crystalgui:actions/add` | a plus sign | add something new |
| <img src="../../../images/css/reference/images/icons/actions-add-file.avif" alt="A page with a blue plus" width="96"> | `crystalgui:actions/add-file` | a page with a blue plus | make a new file |
| <img src="../../../images/css/reference/images/icons/actions-add-folder.avif" alt="A folder with a blue plus" width="96"> | `crystalgui:actions/add-folder` | a folder with a blue plus | make a new folder |
| <img src="../../../images/css/reference/images/icons/actions-save.avif" alt="A floppy disk" width="48"> | `crystalgui:actions/save` | a floppy disk | save |
| <img src="../../../images/css/reference/images/icons/actions-edit.avif" alt="A pencil" width="48"> | `crystalgui:actions/edit` | a pencil | edit something |
| <img src="../../../images/css/reference/images/icons/actions-rename.avif" alt="A text box with a caret at its edge" width="48"> | `crystalgui:actions/rename` | a text box with a caret at its edge | change a name |
| <img src="../../../images/css/reference/images/icons/actions-delete.avif" alt="A bin" width="48"> | `crystalgui:actions/delete` | a bin | delete, or clear a list |
| <img src="../../../images/css/reference/images/icons/actions-undo.avif" alt="An arrow that curves back to the left" width="48"> | `crystalgui:actions/undo` | an arrow that curves back to the left | undo the last change |
| <img src="../../../images/css/reference/images/icons/actions-redo.avif" alt="An arrow that curves on to the right" width="48"> | `crystalgui:actions/redo` | an arrow that curves on to the right | do it again after an undo |
| <img src="../../../images/css/reference/images/icons/actions-cut.avif" alt="Scissors" width="48"> | `crystalgui:actions/cut` | scissors | cut |
| <img src="../../../images/css/reference/images/icons/actions-copy.avif" alt="Two pages, one behind the other" width="48"> | `crystalgui:actions/copy` | two pages, one behind the other | copy |
| <img src="../../../images/css/reference/images/icons/actions-paste.avif" alt="A clipboard" width="48"> | `crystalgui:actions/paste` | a clipboard | paste |
| <img src="../../../images/css/reference/images/icons/actions-duplicate.avif" alt="Two squares, with a plus on the front one" width="48"> | `crystalgui:actions/duplicate` | two squares, with a plus on the front one | make another one of the same thing |
| <img src="../../../images/css/reference/images/icons/actions-reset.avif" alt="An arrow that turns back on itself" width="48"> | `crystalgui:actions/reset` | an arrow that turns back on itself | put a value back to its default |
| <img src="../../../images/css/reference/images/icons/actions-copy-selector.avif" alt="Two pages with a #" width="48"> | `crystalgui:actions/copy-selector` | two pages with a `#` | copy an element's CSS selector |
| <img src="../../../images/css/reference/images/icons/actions-copy-attributes.avif" alt="Two pages with sliders" width="48"> | `crystalgui:actions/copy-attributes` | two pages with sliders | copy an element's settings |
| <img src="../../../images/css/reference/images/icons/actions-paste-attributes.avif" alt="A clipboard with sliders" width="48"> | `crystalgui:actions/paste-attributes` | a clipboard with sliders | paste those settings onto another element |
| <img src="../../../images/css/reference/images/icons/actions-free-transform.avif" alt="A square with a handle on each corner" width="48"> | `crystalgui:actions/free-transform` | a square with a handle on each corner | move, resize or turn something by its handles |
| <img src="../../../images/css/reference/images/icons/actions-quick-fix.avif" alt="A yellow light bulb" width="96"> | `crystalgui:actions/quick-fix` | a yellow light bulb | suggest a fix for a problem |

### Finding and showing

| Icon | Name | What it looks like | Use it to |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/actions-search.avif" alt="A magnifying glass" width="48"> | `crystalgui:actions/search` | a magnifying glass | search |
| <img src="../../../images/css/reference/images/icons/actions-filter.avif" alt="A funnel" width="48"> | `crystalgui:actions/filter` | a funnel | show only what matches |
| <img src="../../../images/css/reference/images/icons/actions-match-case.avif" alt="The letters Cc" width="48"> | `crystalgui:actions/match-case` | the letters *Cc* | treat capital and lowercase letters as different when searching |
| <img src="../../../images/css/reference/images/icons/actions-exact-words.avif" alt="The letter W" width="48"> | `crystalgui:actions/exact-words` | the letter *W* | find whole words only |
| <img src="../../../images/css/reference/images/icons/actions-regex.avif" alt="A dot and a star" width="48"> | `crystalgui:actions/regex` | a dot and a star | search with a regular expression, which is a pattern for text |
| <img src="../../../images/css/reference/images/icons/actions-preserve-case.avif" alt="Two As with an arrow between them" width="48"> | `crystalgui:actions/preserve-case` | two *A*s with an arrow between them | keep each word's capital letters when replacing it |
| <img src="../../../images/css/reference/images/icons/actions-show.avif" alt="An open eye" width="48"> | `crystalgui:actions/show` | an open eye | show something, or say that it's showing |
| <img src="../../../images/css/reference/images/icons/actions-hide.avif" alt="An eye with a line through it" width="48"> | `crystalgui:actions/hide` | an eye with a line through it | hide something, or say that it's hidden |
| <img src="../../../images/css/reference/images/icons/actions-locate.avif" alt="A thin circle with a mark at each side" width="48"> | `crystalgui:actions/locate` | a thin circle with a mark at each side | find the open file or chosen element in a long list |
| <img src="../../../images/css/reference/images/icons/actions-center.avif" alt="A thicker circle with a mark at each side" width="48"> | `crystalgui:actions/center` | a thicker circle with a mark at each side | go back to the middle, as a camera does |
| <img src="../../../images/css/reference/images/icons/actions-expand-all.avif" alt="Two arrowheads that point apart" width="48"> | `crystalgui:actions/expand-all` | two arrowheads that point apart | open every folder in a list |
| <img src="../../../images/css/reference/images/icons/actions-collapse-all.avif" alt="Two arrowheads that point together" width="48"> | `crystalgui:actions/collapse-all` | two arrowheads that point together | close every folder in a list |
| <img src="../../../images/css/reference/images/icons/actions-view-rows.avif" alt="Three dots, each with a line" width="48"> | `crystalgui:actions/view-rows` | three dots, each with a line | show a list as rows |
| <img src="../../../images/css/reference/images/icons/actions-view-cards.avif" alt="Four blocks" width="48"> | `crystalgui:actions/view-cards` | four blocks | show a list as cards |
| <img src="../../../images/css/reference/images/icons/actions-soft-wrap.avif" alt="Lines of text, one with an arrow turning back" width="48"> | `crystalgui:actions/soft-wrap` | lines of text, one with an arrow turning back | move long lines onto the next row, so they fit |

### Moving and menus

| &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Icon&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; | Name | What it looks like | Use it to |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/actions-back.avif" alt="An arrow that points left" width="48"> | `crystalgui:actions/back` | an arrow that points left | go back to the page before |
| <img src="../../../images/css/reference/images/icons/actions-forward.avif" alt="An arrow that points right" width="48"> | `crystalgui:actions/forward` | an arrow that points right | go forward again |
| <img src="../../../images/css/reference/images/icons/actions-fold.avif" alt="A small arrow that points down" width="48"> | `crystalgui:actions/fold` | a small arrow that points down | fold a block of code |
| <img src="../../../images/css/reference/images/icons/actions-unfold.avif" alt="A small arrow that points right" width="48"> | `crystalgui:actions/unfold` | a small arrow that points right | unfold it |
| <img src="../../../images/css/reference/images/icons/actions-fit.avif" alt="A frame with two corners inside" width="48"> | `crystalgui:actions/fit` | a frame with two corners inside | fit a picture into view |
| <img src="../../../images/css/reference/images/icons/actions-full-screen.avif" alt="Four corners that point out" width="48"> | `crystalgui:actions/full-screen` | four corners that point out | fill the screen |
| <img src="../../../images/css/reference/images/icons/actions-exit-full-screen.avif" alt="Four corners that point in" width="48"> | `crystalgui:actions/exit-full-screen` | four corners that point in | leave full screen |
| <img src="../../../images/css/reference/images/icons/actions-actual-size.avif" alt="The ratio 1:1" width="48"> | `crystalgui:actions/actual-size` | the ratio 1:1 | show a picture at its own size |
| <img src="../../../images/css/reference/images/icons/actions-zoom-in.avif" alt="A plus in a circle" width="48"> | `crystalgui:actions/zoom-in` | a plus in a circle | zoom in |
| <img src="../../../images/css/reference/images/icons/actions-zoom-out.avif" alt="A minus in a circle" width="48"> | `crystalgui:actions/zoom-out` | a minus in a circle | zoom out |
| <img src="../../../images/css/reference/images/icons/actions-transparency.avif" alt="Squares like a chessboard's" width="48"> | `crystalgui:actions/transparency` | squares like a chessboard's | show what is see-through |
| <img src="../../../images/css/reference/images/icons/actions-pixel-grid.avif" alt="Two lines across two others" width="48"> | `crystalgui:actions/pixel-grid` | two lines across two others | show the grid between pixels |
| <img src="../../../images/css/reference/images/icons/actions-text-only.avif" alt="Four lines of text" width="48"> | `crystalgui:actions/text-only` | four lines of text | show only a file's text |
| <img src="../../../images/css/reference/images/icons/actions-text-and-preview.avif" alt="Lines of text beside a frame" width="48"> | `crystalgui:actions/text-and-preview` | lines of text beside a frame | show a file's text and its preview |
| <img src="../../../images/css/reference/images/icons/actions-preview-only.avif" alt="A picture of a hill and a sun" width="48"> | `crystalgui:actions/preview-only` | a picture of a hill and a sun | show only a file's preview |
| <img src="../../../images/css/reference/images/icons/actions-preview-below.avif" alt="Lines of text above a frame" width="48"> | `crystalgui:actions/preview-below` | lines of text above a frame | show a file's preview under its text |
| <img src="../../../images/css/reference/images/icons/actions-from-start.avif" alt="A line, then an arrow that points left" width="48"> | `crystalgui:actions/from-start` | a line, then an arrow that points left | play from the start |
| <img src="../../../images/css/reference/images/icons/actions-previous-frame.avif" alt="A triangle that points left, then a bar" width="48"> | `crystalgui:actions/previous-frame` | a triangle that points left, then a bar | go back a frame |
| <img src="../../../images/css/reference/images/icons/actions-next-frame.avif" alt="A bar, then a triangle that points right" width="48"> | `crystalgui:actions/next-frame` | a bar, then a triangle that points right | go on a frame |
| <img src="../../../images/css/reference/images/icons/actions-up.avif" alt="An arrow that points up" width="48"> | `crystalgui:actions/up` | an arrow that points up | go to the one before |
| <img src="../../../images/css/reference/images/icons/actions-down.avif" alt="An arrow that points down" width="48"> | `crystalgui:actions/down` | an arrow that points down | go to the next one |
| <img src="../../../images/css/reference/images/icons/actions-scroll-down.avif" alt="Lines of text with an arrow pointing down" width="48"> | `crystalgui:actions/scroll-down` | lines of text with an arrow pointing down | jump to the end of the text |
| <img src="../../../images/css/reference/images/icons/actions-move-right.avif" alt="Two arrowheads that point right" width="48"> | `crystalgui:actions/move-right` | two arrowheads that point right | send something to the other side |
| <img src="../../../images/css/reference/images/icons/actions-menu.avif" alt="Three lines, one above another" width="48"> | `crystalgui:actions/menu` | three lines, one above another | open the main menu |
| <img src="../../../images/css/reference/images/icons/actions-more.avif" alt="Three dots, one above another" width="48"> | `crystalgui:actions/more` | three dots, one above another | open a menu with the rest of the choices |
| <img src="../../../images/css/reference/images/icons/actions-dropdown-corner.avif" alt="A small triangle in the bottom-right corner" width="48"> | `crystalgui:actions/dropdown-corner` | a small triangle in the bottom-right corner | say that a button also opens a menu |
| <img src="../../../images/css/reference/images/icons/actions-close.avif" alt="An X" width="48"> | `crystalgui:actions/close` | an X | close something |
| <img src="../../../images/css/reference/images/icons/actions-settings.avif" alt="A cog" width="48"> | `crystalgui:actions/settings` | a cog | open the settings |
| <img src="../../../images/css/reference/images/icons/actions-info.avif" alt="An i in a circle" width="48"> | `crystalgui:actions/info` | an i in a circle | show details about something |
| <img src="../../../images/css/reference/images/icons/actions-link.avif" alt="Two links of a chain" width="48"> | `crystalgui:actions/link` | two links of a chain | keep two values the same as each other |
| <img src="../../../images/css/reference/images/icons/actions-pin.avif" alt="A pin" width="48"> | `crystalgui:actions/pin` | a pin | keep a window in front of the others |
| <img src="../../../images/css/reference/images/icons/actions-pin-hover.avif" alt="The same pin, half filled in" width="48"> | `crystalgui:actions/pin-hover` | the same pin, half filled in | the pin while the mouse is over it |
| <img src="../../../images/css/reference/images/icons/actions-pin-on.avif" alt="A blue pin" width="96"> | `crystalgui:actions/pin-on` | a blue pin | the pin while it's on |

### Playing and running

| &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Icon&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; | Name | What it looks like | Use it to |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/actions-play.avif" alt="A triangle that points right" width="48"> | `crystalgui:actions/play` | a triangle that points right | play |
| <img src="../../../images/css/reference/images/icons/actions-pause.avif" alt="Two upright bars" width="48"> | `crystalgui:actions/pause` | two upright bars | pause |
| <img src="../../../images/css/reference/images/icons/actions-stop.avif" alt="A square" width="48"> | `crystalgui:actions/stop` | a square | stop |
| <img src="../../../images/css/reference/images/icons/actions-restart.avif" alt="An arrow that curves clockwise" width="48"> | `crystalgui:actions/restart` | an arrow that curves clockwise | play again from the start |
| <img src="../../../images/css/reference/images/icons/actions-loop.avif" alt="Two arrows that chase each other" width="48"> | `crystalgui:actions/loop` | two arrows that chase each other | play again and again |
| <img src="../../../images/css/reference/images/icons/actions-skip-back.avif" alt="A curved arrow that points back, around a 5" width="48"> | `crystalgui:actions/skip-back` | a curved arrow that points back, around a 5 | go back 5 seconds |
| <img src="../../../images/css/reference/images/icons/actions-skip-forward.avif" alt="A curved arrow that points forward, around a 5" width="48"> | `crystalgui:actions/skip-forward` | a curved arrow that points forward, around a 5 | go forward 5 seconds |
| <img src="../../../images/css/reference/images/icons/actions-skip-back-10.avif" alt="A curved arrow that points back, around a 10" width="48"> | `crystalgui:actions/skip-back-10` | a curved arrow that points back, around a 10 | go back 10 seconds |
| <img src="../../../images/css/reference/images/icons/actions-skip-forward-10.avif" alt="A curved arrow that points forward, around a 10" width="48"> | `crystalgui:actions/skip-forward-10` | a curved arrow that points forward, around a 10 | go forward 10 seconds |
| <img src="../../../images/css/reference/images/icons/actions-speed.avif" alt="A dial with a needle" width="48"> | `crystalgui:actions/speed` | a dial with a needle | choose how fast it plays |
| <img src="../../../images/css/reference/images/icons/actions-volume.avif" alt="A speaker with sound waves" width="48"> | `crystalgui:actions/volume` | a speaker with sound waves | turn the sound off |
| <img src="../../../images/css/reference/images/icons/actions-volume-medium.avif" alt="A speaker with one sound wave" width="48"> | `crystalgui:actions/volume-medium` | a speaker with one sound wave | turn the sound off, when it's at two thirds or less |
| <img src="../../../images/css/reference/images/icons/actions-volume-low.avif" alt="A speaker" width="48"> | `crystalgui:actions/volume-low` | a speaker with no sound waves | turn the sound off, when it's at a third or less |
| <img src="../../../images/css/reference/images/icons/actions-muted.avif" alt="A speaker with a cross" width="48"> | `crystalgui:actions/muted` | a speaker with a cross | turn the sound back on |
| <img src="../../../images/css/reference/images/icons/actions-captions.avif" alt="Two letter Cs in a rounded rectangle" width="48"> | `crystalgui:actions/captions` | two letter Cs in a rounded rectangle | choose a video's subtitles |
| <img src="../../../images/css/reference/images/icons/actions-refresh.avif" alt="Two arrows that make a circle" width="48"> | `crystalgui:actions/refresh` | two arrows that make a circle | load the newest version |
| <img src="../../../images/css/reference/images/icons/actions-rerun.avif" alt="A circular arrow with a green triangle" width="96"> | `crystalgui:actions/rerun` | a circular arrow with a green triangle | run a program again |
| <img src="../../../images/css/reference/images/icons/actions-rerun-disabled.avif" alt="The same arrow and triangle in one colour" width="48"> | `crystalgui:actions/rerun-disabled` | the same arrow and triangle in one colour | run again, while players can't |
| <img src="../../../images/css/reference/images/icons/actions-stop-running.avif" alt="A red square" width="96"> | `crystalgui:actions/stop-running` | a red square | stop a program that's running |
| <img src="../../../images/css/reference/images/icons/actions-stop-disabled.avif" alt="The same square in one colour" width="48"> | `crystalgui:actions/stop-disabled` | the same square in one colour | stop a program, while nothing's running |

---

## status

**How something is.** These say how something is going. They use the element's `color`, so you choose which colour means *error* or *warning* in your app.
The exclamation marks in `error` and `warning`, and the *i* in `info`, are always white. `success` has a green of its own.
Here, the errors have `color: #ff6b5e`, the warning has `#ffc84a` and `info` has `#6cb6ff`.

| &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Icon&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; | Name | What it looks like | What it says |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/status-info.avif" alt="A filled circle with an i" width="48"> | `crystalgui:status/info` | a filled circle with an *i* | something players may want to know |
| <img src="../../../images/css/reference/images/icons/status-warning.avif" alt="A filled triangle with an exclamation mark" width="48"> | `crystalgui:status/warning` | a filled triangle with an exclamation mark | something that might go wrong |
| <img src="../../../images/css/reference/images/icons/status-error.avif" alt="A filled circle with an exclamation mark" width="48"> | `crystalgui:status/error` | a filled circle with an exclamation mark | something that has gone wrong |
| <img src="../../../images/css/reference/images/icons/status-error-small.avif" alt="A filled circle with a cut-out exclamation mark" width="48"> | `crystalgui:status/error-small` | a filled circle with a cut-out exclamation mark | the same, for icons about `16px` wide |
| <img src="../../../images/css/reference/images/icons/status-failure.avif" alt="A small X" width="48"> | `crystalgui:status/failure` | a small X | something that stopped working, such as an app that couldn't start |
| <img src="../../../images/css/reference/images/icons/status-success.avif" alt="A green tick" width="96"> | `crystalgui:status/success` | a green tick | something that worked |
| <img src="../../../images/css/reference/images/icons/status-modified.avif" alt="A dot" width="48"> | `crystalgui:status/modified` | a dot | something that has changed or needs a look, such as a new notification |

---

## files

**What a file is.** Crystal chooses one of these from the end of each file's name. They have colours of their own, except `text`, `font`
and `config`, which use the element's `color`.

| &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Icon&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; | Name | What it looks like | The files it's for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/files-any.avif" alt="A blank page" width="96"> | `crystalgui:files/any` | a blank page | any other file, such as `.jar`, `.zip` and `.class` |
| <img src="../../../images/css/reference/images/icons/files-folder.avif" alt="A folder" width="96"> | `crystalgui:files/folder` | a folder | a folder |
| <img src="../../../images/css/reference/images/icons/files-text.avif" alt="Lines of text" width="48"> | `crystalgui:files/text` | lines of text | `.txt` and `.log`, and code with no icon of its own, such as `.kt` and `.lua` |
| <img src="../../../images/css/reference/images/icons/files-image.avif" alt="A landscape in a blue frame" width="96"> | `crystalgui:files/image` | a landscape in a blue frame | `.png`, `.jpg`, `.gif`, `.webp` and `.svg` |
| <img src="../../../images/css/reference/images/icons/files-font.avif" alt="The letters Aa" width="48"> | `crystalgui:files/font` | the letters *Aa* | `.ttf`, `.otf` and `.woff2` |
| <img src="../../../images/css/reference/images/icons/files-config.avif" alt="A cog" width="48"> | `crystalgui:files/config` | a cog | `.properties`, `.toml` and `.cfg` |
| <img src="../../../images/css/reference/images/icons/files-json.avif" alt="Purple curly brackets" width="96"> | `crystalgui:files/json` | purple curly brackets | `.json` |
| <img src="../../../images/css/reference/images/icons/files-yaml.avif" alt="A red page with a Y" width="96"> | `crystalgui:files/yaml` | a red page with a *Y* | `.yaml` and `.yml` |
| <img src="../../../images/css/reference/images/icons/files-csv.avif" alt="A green box with lines of text" width="96"> | `crystalgui:files/csv` | a green box with lines of text | `.csv` |
| <img src="../../../images/css/reference/images/icons/files-markdown.avif" alt="The letter M with an arrow pointing down" width="96"> | `crystalgui:files/markdown` | the letter *M* with an arrow pointing down | `.md` |
| <img src="../../../images/css/reference/images/icons/files-manifest.avif" alt="An M in a purple frame" width="96"> | `crystalgui:files/manifest` | an *M* in a purple frame | `.mf` |
| <img src="../../../images/css/reference/images/icons/files-css.avif" alt="A blue shield with a 3" width="96"> | `crystalgui:files/css` | a blue shield with a *3* | `.css` |
| <img src="../../../images/css/reference/images/icons/files-html.avif" alt="Green angle brackets" width="96"> | `crystalgui:files/html` | green angle brackets | `.html` |
| <img src="../../../images/css/reference/images/icons/files-xhtml.avif" alt="Blue angle brackets" width="96"> | `crystalgui:files/xhtml` | blue angle brackets | `.xhtml` |
| <img src="../../../images/css/reference/images/icons/files-xml.avif" alt="Orange angle brackets with a slash" width="96"> | `crystalgui:files/xml` | orange angle brackets with a slash | `.xml` |
| <img src="../../../images/css/reference/images/icons/files-java.avif" alt="An orange cup of coffee" width="96"> | `crystalgui:files/java` | an orange cup of coffee | `.java` |
| <img src="../../../images/css/reference/images/icons/files-javascript.avif" alt="The letters JS on yellow" width="96"> | `crystalgui:files/javascript` | the letters *JS* on yellow | `.js` |
| <img src="../../../images/css/reference/images/icons/files-typescript.avif" alt="The letters TS on blue" width="96"> | `crystalgui:files/typescript` | the letters *TS* on blue | `.ts` |
| <img src="../../../images/css/reference/images/icons/files-python.avif" alt="Two snakes, one blue and one yellow" width="96"> | `crystalgui:files/python` | two snakes, one blue and one yellow | `.py` |
| <img src="../../../images/css/reference/images/icons/files-c.avif" alt="A C in a purple hexagon" width="96"> | `crystalgui:files/c` | a *C* in a purple hexagon | `.c`, `.cpp`, `.h` and `.cs` |
| <img src="../../../images/css/reference/images/icons/files-shader.avif" alt="A wheel of every colour" width="48"> | `crystalgui:files/shader` | a wheel of every colour | `.shader` and `.glsl` |
| <img src="../../../images/css/reference/images/icons/files-shadergraph.avif" alt="A page that blends from green and yellow to blue and pink, with a white C and gem on it" width="48"> | `crystalgui:files/shadergraph` | a page that blends from green and yellow to blue and pink, with a white C and gem on it | `.shadergraph`, which CrystalGUI's shader graph editor makes |
| <img src="../../../images/css/reference/images/icons/files-cgui.avif" alt="A green and purple page with a C and a pink gem on it" width="48"> | `crystalgui:files/cgui` | a green and purple page with a C and a pink gem on it | `.cgui`, which CrystalGUI's UI Builder makes |

---

## symbols

**What a name in code is.** Crystal shows these beside the names in your code. They have colours of their own. `static-mark`, `final-mark`
and `runnable-mark` are small, because they go on top of another symbol. To put one on top, list it first:
`overlay: icon("crystalgui:symbols/static-mark"), icon("crystalgui:symbols/method")`.

| &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Icon&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/symbols-class.avif" alt="A C in a blue circle" width="96"> | `crystalgui:symbols/class` | a *C* in a blue circle | a class |
| <img src="../../../images/css/reference/images/icons/symbols-class-abstract.avif" alt="The same, with gaps in its circle" width="96"> | `crystalgui:symbols/class-abstract` | the same, with gaps in its circle | an abstract class |
| <img src="../../../images/css/reference/images/icons/symbols-interface.avif" alt="An I in a green circle" width="96"> | `crystalgui:symbols/interface` | an *I* in a green circle | an interface |
| <img src="../../../images/css/reference/images/icons/symbols-enum.avif" alt="An E in a purple circle" width="96"> | `crystalgui:symbols/enum` | an *E* in a purple circle | an enum, and each of its values |
| <img src="../../../images/css/reference/images/icons/symbols-record.avif" alt="An R in a blue circle" width="96"> | `crystalgui:symbols/record` | an *R* in a blue circle | a record |
| <img src="../../../images/css/reference/images/icons/symbols-annotation.avif" alt="An @ in a green circle" width="96"> | `crystalgui:symbols/annotation` | an *@* in a green circle | an annotation, such as `@Override` |
| <img src="../../../images/css/reference/images/icons/symbols-exception.avif" alt="A lightning bolt in a yellow circle" width="96"> | `crystalgui:symbols/exception` | a lightning bolt in a yellow circle | an exception |
| <img src="../../../images/css/reference/images/icons/symbols-constructor.avif" alt="An m in a red circle, with a star" width="96"> | `crystalgui:symbols/constructor` | an *m* in a red circle, with a star | a constructor |
| <img src="../../../images/css/reference/images/icons/symbols-method.avif" alt="An m in a red circle" width="96"> | `crystalgui:symbols/method` | an *m* in a red circle | a method |
| <img src="../../../images/css/reference/images/icons/symbols-method-abstract.avif" alt="The same, with gaps in its circle" width="96"> | `crystalgui:symbols/method-abstract` | the same, with gaps in its circle | an abstract method |
| <img src="../../../images/css/reference/images/icons/symbols-field.avif" alt="An f in an orange circle" width="96"> | `crystalgui:symbols/field` | an *f* in an orange circle | a field |
| <img src="../../../images/css/reference/images/icons/symbols-parameter.avif" alt="A p in an orange circle" width="96"> | `crystalgui:symbols/parameter` | a *p* in an orange circle | a parameter |
| <img src="../../../images/css/reference/images/icons/symbols-variable.avif" alt="A v in an orange circle" width="96"> | `crystalgui:symbols/variable` | a *v* in an orange circle | a variable inside a method |
| <img src="../../../images/css/reference/images/icons/symbols-package.avif" alt="A folder with a dot" width="96"> | `crystalgui:symbols/package` | a folder with a dot | a package |
| <img src="../../../images/css/reference/images/icons/symbols-module.avif" alt="A folder with a blue square" width="96"> | `crystalgui:symbols/module` | a folder with a blue square | a module, which is one part of a bigger project |
| <img src="../../../images/css/reference/images/icons/symbols-source-root.avif" alt="A blue folder" width="96"> | `crystalgui:symbols/source-root` | a blue folder | the folder a project's code starts in |
| <img src="../../../images/css/reference/images/icons/symbols-resources-root.avif" alt="A violet folder" width="96"> | `crystalgui:symbols/resources-root` | a violet folder | the folder a project's stylesheets, pictures and other files are in |
| <img src="../../../images/css/reference/images/icons/symbols-static-mark.avif" alt="A small diamond in the bottom-left corner" width="96"> | `crystalgui:symbols/static-mark` | a small diamond in the bottom-left corner | goes on top of another symbol, to say it's `static` |
| <img src="../../../images/css/reference/images/icons/symbols-final-mark.avif" alt="A small pin in the top-left corner" width="96"> | `crystalgui:symbols/final-mark` | a small pin in the top-left corner | goes on top of another symbol, to say it's `final` |
| <img src="../../../images/css/reference/images/icons/symbols-runnable-mark.avif" alt="A small green arrow in the top-right corner" width="96"> | `crystalgui:symbols/runnable-mark` | a small green arrow in the top-right corner | goes on top of another symbol, to say you can run it |

---

## elements

**An element in the UI Builder.** The UI Builder is CrystalGUI's app for making pages without code. It shows one of these beside each element. **Most are
named after an element's [type](../element-types.md)**, so the icon for a `tabview` is `elements/tabview`. They use the
element's `color`.

### How an element arranges what's inside it

| Icon | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/elements-column.avif" alt="Three bars, one above another" width="48"> | `crystalgui:elements/column` | three bars, one above another | elements in a column |
| <img src="../../../images/css/reference/images/icons/elements-row.avif" alt="Three bars, side by side" width="48"> | `crystalgui:elements/row` | three bars, side by side | elements in a row |
| <img src="../../../images/css/reference/images/icons/elements-wrap.avif" alt="Two squares, with a third on the next line" width="48"> | `crystalgui:elements/wrap` | two squares, with a third on the next line | elements that go onto a new line when they run out of space |
| <img src="../../../images/css/reference/images/icons/elements-grid.avif" alt="Four squares" width="48"> | `crystalgui:elements/grid` | four squares | elements in a grid |
| <img src="../../../images/css/reference/images/icons/elements-absolute.avif" alt="A dashed square with a small one in its corner" width="48"> | `crystalgui:elements/absolute` | a dashed square with a small one in its corner | an element with `position: absolute` |
| <img src="../../../images/css/reference/images/icons/elements-frame.avif" alt="The four corners of a square" width="48"> | `crystalgui:elements/frame` | the four corners of a square | an element with nothing inside it |
| <img src="../../../images/css/reference/images/icons/elements-component.avif" alt="A diamond outline" width="48"> | `crystalgui:elements/component` | a diamond outline | an element with no icon of its own |
| <img src="../../../images/css/reference/images/icons/elements-instance.avif" alt="A solid diamond" width="48"> | `crystalgui:elements/instance` | a solid diamond | one UI Builder document placed inside another |

### Text, buttons and other controls

| Icon | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/elements-text.avif" alt="The letter T" width="48"> | `crystalgui:elements/text` | the letter *T* | text |
| <img src="../../../images/css/reference/images/icons/elements-button.avif" alt="A pill with a line inside" width="48"> | `crystalgui:elements/button` | a pill with a line inside | a button |
| <img src="../../../images/css/reference/images/icons/elements-checkbox.avif" alt="A square with a tick" width="48"> | `crystalgui:elements/checkbox` | a square with a tick | a checkbox |
| <img src="../../../images/css/reference/images/icons/elements-switch.avif" alt="A pill with a dot on the right" width="48"> | `crystalgui:elements/switch` | a pill with a dot on the right | a switch |
| <img src="../../../images/css/reference/images/icons/elements-slider.avif" alt="A line with a round handle" width="48"> | `crystalgui:elements/slider` | a line with a round handle | a slider |
| <img src="../../../images/css/reference/images/icons/elements-progressbar.avif" alt="A pill that's half full" width="48"> | `crystalgui:elements/progressbar` | a pill that's half full | a progress bar |
| <img src="../../../images/css/reference/images/icons/elements-textfield.avif" alt="A box with a caret at its left" width="48"> | `crystalgui:elements/textfield` | a box with a caret at its left | a text box |
| <img src="../../../images/css/reference/images/icons/elements-searchfield.avif" alt="A pill with a magnifying glass" width="48"> | `crystalgui:elements/searchfield` | a pill with a magnifying glass | a search box |
| <img src="../../../images/css/reference/images/icons/elements-dropdown.avif" alt="A box with an arrowhead" width="48"> | `crystalgui:elements/dropdown` | a box with an arrowhead | a dropdown list |
| <img src="../../../images/css/reference/images/icons/elements-colorselector.avif" alt="A circle, half filled in" width="48"> | `crystalgui:elements/colorselector` | a circle, half filled in | a colour picker |
| <img src="../../../images/css/reference/images/icons/elements-symbolicon.avif" alt="A star outline" width="48"> | `crystalgui:elements/symbolicon` | a star outline | an icon for a class, a method or another symbol in code |
| <img src="../../../images/css/reference/images/icons/elements-htmlview.avif" alt="Lines of text, some shorter" width="48"> | `crystalgui:elements/htmlview` | lines of text, some shorter | a page of text, with headings, links and lists |
| <img src="../../../images/css/reference/images/icons/elements-radarchart.avif" alt="A pentagon inside a pentagon" width="48"> | `crystalgui:elements/radarchart` | a pentagon inside a pentagon | a radar chart |

### Lists, pages and panels

| Icon | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/elements-listview.avif" alt="A list with dots" width="48"> | `crystalgui:elements/listview` | a list with dots | a list |
| <img src="../../../images/css/reference/images/icons/elements-treeview.avif" alt="A list that branches" width="48"> | `crystalgui:elements/treeview` | a list that branches | a list whose rows open to show more |
| <img src="../../../images/css/reference/images/icons/elements-tableview.avif" alt="A table with a heading row" width="48"> | `crystalgui:elements/tableview` | a table with a heading row | a table |
| <img src="../../../images/css/reference/images/icons/elements-tab.avif" alt="The outline of a tab" width="48"> | `crystalgui:elements/tab` | the outline of a tab | one tab |
| <img src="../../../images/css/reference/images/icons/elements-tabview.avif" alt="A page with a tab on top" width="48"> | `crystalgui:elements/tabview` | a page with a tab on top | tabs and their pages |
| <img src="../../../images/css/reference/images/icons/elements-pagestack.avif" alt="A page in front of another" width="48"> | `crystalgui:elements/pagestack` | a page in front of another | several pages, with one showing at a time |
| <img src="../../../images/css/reference/images/icons/elements-splitview.avif" alt="A square cut in two" width="48"> | `crystalgui:elements/splitview` | a square cut in two | two panels with a bar to drag between them |
| <img src="../../../images/css/reference/images/icons/elements-scrollerview.avif" alt="A square with a scrollbar in its corner" width="48"> | `crystalgui:elements/scrollerview` | a square with a scrollbar in its corner | a panel that scrolls |
| <img src="../../../images/css/reference/images/icons/elements-scroller.avif" alt="A scrollbar" width="48"> | `crystalgui:elements/scroller` | a scrollbar | a scrollbar |

### Menus and popups

| Icon | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/elements-menu.avif" alt="A page with lines" width="48"> | `crystalgui:elements/menu` | a page with lines | a menu |
| <img src="../../../images/css/reference/images/icons/elements-menuitem.avif" alt="A short arrow" width="48"> | `crystalgui:elements/menuitem` | a short arrow | one choice in a menu |
| <img src="../../../images/css/reference/images/icons/elements-popover.avif" alt="A speech bubble" width="48"> | `crystalgui:elements/popover` | a speech bubble | a panel that pops up beside an element |
| <img src="../../../images/css/reference/images/icons/elements-tooltip.avif" alt="A small speech bubble" width="48"> | `crystalgui:elements/tooltip` | a small speech bubble | a tooltip |
| <img src="../../../images/css/reference/images/icons/elements-dialog.avif" alt="A window with a small button" width="48"> | `crystalgui:elements/dialog` | a window with a small button | a dialog |

### Rows of settings

| Icon | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/elements-configurator.avif" alt="Two labels, each with a box" width="48"> | `crystalgui:elements/configurator` | two labels, each with a box | a label and its setting |
| <img src="../../../images/css/reference/images/icons/elements-headercontrol.avif" alt="A thick line above a thin one" width="48"> | `crystalgui:elements/headercontrol` | a thick line above a thin one | a heading |
| <img src="../../../images/css/reference/images/icons/elements-infocontrol.avif" alt="An i in a circle" width="48"> | `crystalgui:elements/infocontrol` | an *i* in a circle | a value players can read but not change |
| <img src="../../../images/css/reference/images/icons/elements-notecontrol.avif" alt="A page with a folded corner" width="48"> | `crystalgui:elements/notecontrol` | a page with a folded corner | a paragraph of text |
| <img src="../../../images/css/reference/images/icons/elements-numbercontrol.avif" alt="A box with a #" width="48"> | `crystalgui:elements/numbercontrol` | a box with a `#` | a number |
| <img src="../../../images/css/reference/images/icons/elements-vectorcontrol.avif" alt="Three boxes in a row" width="48"> | `crystalgui:elements/vectorcontrol` | three boxes in a row | two, three or four numbers that belong together |
| <img src="../../../images/css/reference/images/icons/elements-matrixcontrol.avif" alt="Four small squares in square brackets" width="48"> | `crystalgui:elements/matrixcontrol` | four small squares in square brackets | a grid of numbers |
| <img src="../../../images/css/reference/images/icons/elements-anchorcontrol.avif" alt="Nine dots, with a big one in the middle" width="48"> | `crystalgui:elements/anchorcontrol` | nine dots, with a big one in the middle | a point on a box, chosen from nine |
| <img src="../../../images/css/reference/images/icons/elements-maskcontrol.avif" alt="Four boxes, two of them filled in" width="48"> | `crystalgui:elements/maskcontrol` | four boxes, two of them filled in | several choices that can be on at once |
| <img src="../../../images/css/reference/images/icons/elements-arraycontrol.avif" alt="A list with a plus" width="48"> | `crystalgui:elements/arraycontrol` | a list with a plus | a list you can add to |
| <img src="../../../images/css/reference/images/icons/elements-classchips.avif" alt="Four pills, one of them a plus" width="48"> | `crystalgui:elements/classchips` | four pills, one of them a plus | a list of names, such as an element's classes |
| <img src="../../../images/css/reference/images/icons/elements-assetcontrol.avif" alt="A picture in a frame" width="48"> | `crystalgui:elements/assetcontrol` | a picture in a frame | the path of a file, such as a picture |
| <img src="../../../images/css/reference/images/icons/elements-picturecontrol.avif" alt="A picture frame" width="48"> | `crystalgui:elements/picturecontrol` | a picture | a setting that holds a picture |

---

## meshes

**A 3D shape.** These choose the shape that a shader is shown on in Crystal. They use the element's `color`.

| Icon | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/meshes-sphere.avif" alt="A ball" width="48"> | `crystalgui:meshes/sphere` | a ball | a ball |
| <img src="../../../images/css/reference/images/icons/meshes-cube.avif" alt="A cube" width="48"> | `crystalgui:meshes/cube` | a cube | a cube |
| <img src="../../../images/css/reference/images/icons/meshes-cylinder.avif" alt="A cylinder" width="48"> | `crystalgui:meshes/cylinder` | a cylinder | a cylinder |
| <img src="../../../images/css/reference/images/icons/meshes-capsule.avif" alt="A pill standing on its end" width="48"> | `crystalgui:meshes/capsule` | a pill standing on its end | a capsule |
| <img src="../../../images/css/reference/images/icons/meshes-quad.avif" alt="A square cut in four" width="48"> | `crystalgui:meshes/quad` | a square cut in four | a flat square |
| <img src="../../../images/css/reference/images/icons/meshes-custom.avif" alt="A gem" width="48"> | `crystalgui:meshes/custom` | a gem | a model of your own |

---

## panels

**A panel in an editor.** These open the panels at the sides of Crystal. They use the element's `color`.

| Icon | Name | What it looks like | What it opens |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/panels-project.avif" alt="A folder outline" width="48"> | `crystalgui:panels/project` | a folder outline | the project's files |
| <img src="../../../images/css/reference/images/icons/panels-hierarchy.avif" alt="A box with three below it" width="48"> | `crystalgui:panels/hierarchy` | a box with three below it | the UI Builder's list of a page's elements |
| <img src="../../../images/css/reference/images/icons/panels-library.avif" alt="Four square outlines" width="48"> | `crystalgui:panels/library` | four square outlines | the UI Builder's elements to add to a page |
| <img src="../../../images/css/reference/images/icons/panels-problems.avif" alt="An exclamation mark in a circle" width="48"> | `crystalgui:panels/problems` | an exclamation mark in a circle | the list of errors and warnings |
| <img src="../../../images/css/reference/images/icons/panels-notifications.avif" alt="A bell" width="48"> | `crystalgui:panels/notifications` | a bell | the notifications |
| <img src="../../../images/css/reference/images/icons/panels-profiler.avif" alt="A line with a spike, like a heartbeat" width="48"> | `crystalgui:panels/profiler` | a line with a spike, like a heartbeat | the frame profiler, which shows what each frame spends its time on |
| <img src="../../../images/css/reference/images/icons/panels-run.avif" alt="A triangle outline" width="48"> | `crystalgui:panels/run` | a triangle outline | the output of programs you run |

---

## window

**A window's own buttons.** These are the buttons in a window's title bar, beside `actions/close` and `actions/pin`. They use the element's `color`.

| Icon | Name | What it looks like | What it does |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/window-minimize.avif" alt="A flat line" width="48"> | `crystalgui:window/minimize` | a flat line | minimize the window |
| <img src="../../../images/css/reference/images/icons/window-maximize.avif" alt="A square" width="48"> | `crystalgui:window/maximize` | a square | make the window fill the desktop |
| <img src="../../../images/css/reference/images/icons/window-restore.avif" alt="Two squares, one behind the other" width="48"> | `crystalgui:window/restore` | two squares, one behind the other | put a maximized window back to its old size |
| <img src="../../../images/css/reference/images/icons/window-dock.avif" alt="An arrow pointing into a corner" width="48"> | `crystalgui:window/dock` | an arrow pointing into a corner | put a window of its own back into the editor |

---

## apps

**CrystalGUI's apps.** These are the logos of CrystalGUI's own apps, in colours of their own. **Give your app a logo of its own instead**, so
players can tell it apart.

| Icon | Name | What it looks like | What it's for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/apps-launcher.avif" alt="A C with a gem" width="48"> | `crystalgui:apps/launcher` | a *C* with a gem | the Start button on CrystalGUI's taskbar |
| <img src="../../../images/css/reference/images/icons/apps-crystal.avif" alt="A C with a gem, on a blue and pink tile" width="48"> | `crystalgui:apps/crystal` | a *C* with a gem, on a blue and pink tile | Crystal |
| <img src="../../../images/css/reference/images/icons/apps-vfx-lab.avif" alt="A glowing star with rings around it" width="48"> | `crystalgui:apps/vfx-lab` | a glowing star with rings around it | VFX Lab |
| <img src="../../../images/css/reference/images/icons/apps-cue-selector.avif" alt="An orange spark" width="48"> | `crystalgui:apps/cue-selector` | an orange spark | Cue Selector |
| <img src="../../../images/css/reference/images/icons/apps-frame-profiler.avif" alt="A green, yellow and red bar chart" width="48"> | `crystalgui:apps/frame-profiler` | a green, yellow and red bar chart | Frame Profiler |
| <img src="../../../images/css/reference/images/icons/apps-app-inspector.avif" alt="A magnifying glass over a window" width="48"> | `crystalgui:apps/app-inspector` | a magnifying glass over a window, on a green and blue tile | Application Inspector |
| <img src="../../../images/css/reference/images/icons/apps-game-gallery.avif" alt="A green emerald" width="48"> | `crystalgui:apps/game-gallery` | a glowing green emerald, on a dark tile | Game Gallery |
| <img src="../../../images/css/reference/images/icons/apps-watch-together.avif" alt="A white screen with a play mark and three dots, on a red tile" width="48"> | `crystalgui:apps/watch-together` | a screen with a play mark over three viewers, on a red tile | Watch Together |
| <img src="../../../images/css/reference/images/icons/apps-inventory.avif" alt="A wooden chest" width="48"> | `crystalgui:apps/inventory` | a wooden chest with light under its lid, on a dark tile | Inventory |
| <img src="../../../images/css/reference/images/icons/apps-search.avif" alt="A blue and pink magnifying glass" width="48"> | `crystalgui:apps/search` | a magnifying glass, from blue to pink | the launcher's search box |
| <img src="../../../images/css/reference/images/icons/apps-monogram.avif" alt="An empty dark tile" width="48"> | `crystalgui:apps/monogram` | an empty dark tile | goes behind the first letter of an app's title, when the app has no icon |

---

## emoji

**The emoji picker's groups.** These are the tabs in the emoji picker. They're drawn thicker than the others, so they're clear when they're small. They
use the element's `color`.

| Icon | Name | What it looks like | What it stands for |
|---|---|---|---|
| <img src="../../../images/css/reference/images/icons/emoji-star.avif" alt="A star" width="48"> | `crystalgui:emoji/star` | a star | favourites |
| <img src="../../../images/css/reference/images/icons/emoji-clock.avif" alt="A clock" width="48"> | `crystalgui:emoji/clock` | a clock | the emoji you use most |
| <img src="../../../images/css/reference/images/icons/emoji-people.avif" alt="A smiling face" width="48"> | `crystalgui:emoji/people` | a smiling face | faces and people |
| <img src="../../../images/css/reference/images/icons/emoji-nature.avif" alt="A leaf" width="48"> | `crystalgui:emoji/nature` | a leaf | animals and plants |
| <img src="../../../images/css/reference/images/icons/emoji-food.avif" alt="A steaming bowl" width="48"> | `crystalgui:emoji/food` | a steaming bowl | food and drink |
| <img src="../../../images/css/reference/images/icons/emoji-activity.avif" alt="A game controller" width="48"> | `crystalgui:emoji/activity` | a game controller | sports and games |
| <img src="../../../images/css/reference/images/icons/emoji-travel.avif" alt="A bicycle" width="48"> | `crystalgui:emoji/travel` | a bicycle | travel and places |
| <img src="../../../images/css/reference/images/icons/emoji-objects.avif" alt="A desk lamp" width="48"> | `crystalgui:emoji/objects` | a desk lamp | objects |
| <img src="../../../images/css/reference/images/icons/emoji-symbols.avif" alt="A heart" width="48"> | `crystalgui:emoji/symbols` | a heart | symbols |
| <img src="../../../images/css/reference/images/icons/emoji-flags.avif" alt="A flag" width="48"> | `crystalgui:emoji/flags` | a flag | flags |
| <img src="../../../images/css/reference/images/icons/emoji-chevron-down.avif" alt="An arrowhead that points down" width="48"> | `crystalgui:emoji/chevron-down` | an arrowhead that points down | a group that's open |
| <img src="../../../images/css/reference/images/icons/emoji-chevron-right.avif" alt="An arrowhead that points right" width="48"> | `crystalgui:emoji/chevron-right` | an arrowhead that points right | a group that's closed |

---

## Related

- [icon()](image-values.md#icon) has every part you can write in its brackets.
- [Add icons](../../styling/icons.md) is a guide to using icons, and drawing your own.
- [Learn from real drawings](../../../svg/core/README.md#learn-from-real-drawings) shows how some of these are drawn, and has their files.
- [overlay](overlays.md#overlay) has the properties for an icon's size and position.
- [shape()](image-values.md#shape) has 16 simple shapes, such as a tick and arrowheads, that don't need a file.
