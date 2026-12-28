---
title: Text boxes: the caret and selection
description: Every value for how a text box shows where players are typing, and for what text players can select.
sidebar_position: 5
kind: reference
---

# Text boxes: the caret and selection

<!-- remake: python tools/studio/studio.py take css/reference/text/text-boxes -->

These properties choose how a text box shows where players are typing, and which text players can select.

**They change three kinds of text:**

- **Text you make with `UIText`**, whose CSS type is `text`. Text that's a **part** of another element, such as a
  button's word *Accept*, is a `UIText` too. The button made it, so it gets these properties from the button.
- **The text players type in a text box** (`TextField`, type `textfield`).
- **The text in the code editor** (`TextEditor`, type `texteditor`).

**All of them but [user-select](#user-select) are inherited.** So you can put them on a container, and all the text inside it uses them.
[Inheritance: pass styles down to what's inside](../../core/07-inheritance.md)
explains how that works.

**At the moment, text boxes and the code editor don't use all of them.** A *no* in this table means the property
doesn't change that kind of text. A dash means there's nothing for it to change: players can't type in a `UIText`, so it
has no caret and no selection:

| Properties | `UIText` | Text box | Code editor |
|---|---|---|---|
| [caret-color](#caret-color) | – | yes | no |
| [caret-width](#caret-width), [caret-shape](#caret-shape) | – | yes | yes |

<details>
<summary>The rest of the CSS in these pictures</summary>

Each label is the CSS that's different in that panel, on the text box.

**The text box pictures have this instead:**

```css
textfield {
    width: 340px;
    height: 56px;
    color: #f8fafc;
    font-size: 30px;
}
```

</details>

**The properties, by what they change:**

| Property | What it does |
|---|---|
| **[Where players type](#where-players-type)** | |
| [caret-color](#caret-color) | sets the colour of the line that shows where players are typing |
| [caret-width](#caret-width) | sets how thick that line is |
| [caret-shape](#caret-shape) | turns it into a block, or a line under the letter |
| [caret-animation](#caret-animation) | stops the caret blinking |
| [caret](#caret) | sets its colour, shape and blinking at once |
| [field-sizing](#field-sizing) | makes a text box as wide as its text, or a set width |
| [user-select](#user-select) | sets which text players can select and copy |

- **The colours of selected text** come from [::selection](../selectors/pseudo-elements.md#selection).
- **`currentcolor`** means the element's own [color](effects.md#color).

For lengths and colours, see [Units](../values/units.md) and [Colours](../values/colours.md).

---

## Where players type

These only change text boxes. The **caret** is the thin line that shows where the next letter players type will go, and
the **selection** is the text players have marked, such as by dragging across it.

A text box showing a gold caret after the words, then with all the words selected in see-through gold. A text box shows
one or the other, never both at once:

<p><img src="../../../images/css/reference/text/text-boxes/where-players-type.avif" alt="Two dark text boxes with a blue edge and the words Feed the wolves. In the first, a gold line stands after the words. In the second, the words have a gold background" width="560"></p>

<details>
<summary>The CSS in these pictures</summary>

The pictures here have this CSS, as well as the CSS in their labels:

```css
textfield {
    width: 340px;
    height: 56px;
    color: #f8fafc;
    font-size: 30px;
}
```

</details>

---

### caret-color

Sets the colour of the **caret**, the thin line in a text box that shows where the next letter players type will go.

The caret after *wolves*, in the text's white, then in gold:

<p><img src="../../../images/css/reference/text/text-boxes/caret-color.avif" alt="Two dark text boxes with a blue edge and the words Feed the wolves. A thin line stands after the words: white in the first, gold in the second" width="560"></p>

```css
textfield {
    color: #f4e9d8;
    caret-color: gold;
}
```

The words players type stay cream, and the caret is gold, so it stands out from them.

**Values**

| Value | What it does | Try |
|---|---|---|
| A colour | colours the caret | `caret-color: gold` |
| `currentcolor` | uses the text's own [color](effects.md#color) | `caret-color: currentcolor` |

**How it combines:** the caret blinks, and only shows while the text box has focus, which means it gets the player's key
presses. It doesn't show while some of the text is selected.

- **At the moment, the code editor doesn't use `caret-color`.** It draws its caret in its own colour.

**Default:** `currentcolor` · **Inherited:** yes · **Animates:** yes

**Used in:** no guides at the moment

---

### caret-width

Sets how thick the caret is.

A caret `1px` thick, then `3px` thick:

<p><img src="../../../images/css/reference/text/text-boxes/caret-width.avif" alt="Two dark text boxes with a blue edge and the words Feed the wolves. The line after the words is thin in the first and thicker in the second" width="560"></p>

```css
textfield {
    caret-width: 2px;
}
```

**Values**

| Value | What it does | Try |
|---|---|---|
| A length in `px` | sets the thickness | `caret-width: 3px` |

**How it combines:** text boxes and the code editor both use it. The built-in styles give the code editor `2px`.

**Default:** `1px` · **Inherited:** yes · **Animates:** yes

**Used in:** no guides at the moment

---

### caret-shape

Chooses what the caret looks like.

The caret just before the *o* in *wolves*, as a bar, a block and an underscore:

<p><img src="../../../images/css/reference/text/text-boxes/caret-shape.avif" alt="Three dark text boxes with the words Feed the wolves. In the first, an upright line stands before the o. In the second, a pale block covers the o. In the third, a short line lies under it" width="560"></p>

```css
textfield {
    caret-shape: block;
}
```

**Values**

| Value | What it does | Try |
|---|---|---|
| `auto` | the control's own: a bar, unless the code editor's Java says otherwise | `caret-shape: auto` |
| `bar` | an upright line between two letters | `caret-shape: bar` |
| `block` | covers the letter after the caret | `caret-shape: block` |
| `underscore` | a line under that letter, as thick as [caret-width](#caret-width) | `caret-shape: underscore` |

**How it combines:** in a text box, the block is half see-through, so the letter under it still shows. Its colour is
[caret-color](#caret-color)'s.

**Default:** `auto` · **Inherited:** yes · **Animates:** no

**Used in:** no guides at the moment

---

### caret-animation

Chooses whether the caret blinks. The **caret** is the line that shows where players are typing.

```css
textfield {
    caret-animation: manual;
}
```

The caret stays on without blinking.

**Values**

| Value | What it does | Try |
|---|---|---|
| `auto` | blinks, about once a second | `caret-animation: auto` |
| `manual` | stays on | `caret-animation: manual` |

**How it combines:** it changes the text box and the code editor alike.

**Default:** `auto` · **Inherited:** yes · **Animates:** no

**Used in:** no guides at the moment

---

### caret

Sets [caret-color](#caret-color), [caret-animation](#caret-animation) and [caret-shape](#caret-shape) at once.

```css
textfield {
    caret: gold block manual;
}
```

A gold block that doesn't blink.

**Values**

Write any of a colour, `manual`, and `bar`, `block` or `underscore`, in any order. `auto` stands for any of the three at
its default value.

**How it combines:** it's a shorthand, so anything you leave out is set back to its default value.

**Default:** `auto` · **Inherited:** yes · **Animates:** its colour does

**Used in:** no guides at the moment

---

### field-sizing

Chooses how wide a text box is when your CSS doesn't give it a width.

```css
textfield.pin {
    field-sizing: fixed;
}
```

This text box is as wide as twenty `0` characters, whatever is typed in it.

**Values**

| Value | What it does | Try |
|---|---|---|
| `content` | as wide as its text, growing as players type. Text boxes start this way | `field-sizing: content` |
| `fixed` | as wide as twenty `0` characters | `field-sizing: fixed` |

**How it combines:** a [width](../layout/basics/size.md#width) wins over both. In a column, a text box usually stretches across
its container, so you only see this in a row or with [align-self](../layout/basics/flexbox.md#align-self).

- **At the moment, the code editor doesn't use it.**

**Default:** `fixed`, but CrystalGUI's text boxes set `content` · **Inherited:** no · **Animates:** no

**Used in:** no guides at the moment

---

### user-select

Sets which text players can select with the mouse, and then copy.

**In an app, players can't select text until you say so.** CrystalGUI's default CSS rules set `user-select: none` on the
whole app, so dragging over a label or a button does nothing. **Text boxes, web and Markdown pages, and the text in SVG
pictures can be selected already.**

The same drag, from one label to the next:

<p><img src="../../../images/css/reference/text/text-boxes/user-select-text.avif" alt="Two dark panels, each with the lines Wolf den and Feed the wolves before dark. In the first, the drag has put a coloured background behind words on both lines. In the second, neither line has one" width="560"></p>

```css
.quest-note {
    user-select: text;
}
```

`.quest-note` is a panel your Java made, with the two labels in it:

```java
UIElement note = new UIElement();
note.addClass("quest-note");
note.append(new UIText("Wolf den"));
note.append(new UIText("Feed the wolves before dark"));
```

Players can now drag across the note, double click a word, click three times for a paragraph, and copy it with Ctrl+C or
the right-click menu. With the keys, Ctrl+A takes all the text they can select there, and Shift with the arrows, Home or End moves the end of
the selection.

**In a text box, the value changes what a drag or a click takes.** The same drag, from the middle of the words to their
start:

<p><img src="../../../images/css/reference/text/text-boxes/user-select.avif" alt="Three dark text boxes with the words Feed the wolves after the same drag. With auto, the words the mouse crossed have a coloured background. With all, every word has it. With none, no word does, and a thin line stands where the drag began" width="560"></p>

```css
textfield.invite-code {
    user-select: all;
}
```

One click selects the whole code, so players can copy it.

**Values**

| Value | What it does | Try |
|---|---|---|
| `text` | players can select it. A drag can start in it and run on into other text they can select | `user-select: text` |
| `contain` | players can select it, and a drag that starts inside it stays inside it | `user-select: contain` |
| `all` | one click selects the whole element | `user-select: all` |
| `none` | dragging over it selects nothing. In a text box, a click still puts the caret there | `user-select: none` |
| `auto` | `all` or `none` if the element around it has that value, and `text` if not | `user-select: auto` |

**How it combines:**

- **A text box isn't stopped by the app's `none`.** Players can select what they type unless you set `none` on the box or
  on something around it.
- **Keys still select in a text box with `none`,** such as Shift with an arrow, so players can still copy.

**Default:** `auto` · **Inherited:** no · **Animates:** no

**Used in:** no guides at the moment

---

## Long words and lines under them

A text box can cut off words that don't fit with *…*, and draw lines under what's in it. Here, nobody's typing in the
box, and its words are too long for it:

<p><img src="../../../images/css/reference/text/text-boxes/box-lines.avif" alt="Three dark text boxes with the words Feed the wolves before nightfall. The first cuts the words off at its edge. The second ends in an ellipsis. The third has a wavy gold underline" width="400"></p>

<details>
<summary>The CSS in these pictures</summary>

The pictures here have this CSS, as well as the CSS in their labels:

```css
textfield {
    width: 340px;
    height: 56px;
    color: #f8fafc;
    font-size: 30px;
}
```

</details>

```css
textfield {
    text-overflow: ellipsis;
    text-decoration: underline wavy gold;
}
```

- **The *…* goes away while a player types in the box,** and the box scrolls to keep their cursor in view.
- [text-overflow](lines-and-wrapping.md#text-overflow) and
  [text-decoration](lines-and-wrapping.md#text-decoration-line) have the rest of what they take.

---

### -webkit-text-security

Draws every character of a `UIText` as a dot, the way a website hides a password. It's for text on screen that shouldn't
be read over a player's shoulder, such as a server's join code on a stream.

```java
UIText code = new UIText("WOLF-4821");
code.addClass("code");
```

```css
.code {
    -webkit-text-security: disc;
}

.code:hover {
    -webkit-text-security: none;
}
```

The code is nine dots until the player points at it.

<p><img src="../../../images/css/reference/text/text-boxes/webkit-text-security.avif" alt="A join code twice. At rest it is drawn as nine dots. With the mouse over it, it reads WOLF-4821" width="724"></p>

**Values**

| Value | What each character is drawn as | Try |
|---|---|---|
| `none` | itself | `-webkit-text-security: none` |
| `disc` | • | `-webkit-text-security: disc` |
| `circle` | ◦ | `-webkit-text-security: circle` |
| `square` | ▪ | `-webkit-text-security: square` |

**How it combines:**

- **A player who selects and copies it gets the dots too,** if [user-select](#user-select) lets them
  select it at all. The text in your Java doesn't change.
- **It works on a `UIText`.** A `TextField` draws what players type as it is.

**Default:** `none` · **Inherited:** yes · **Animates:** no

**Used in:** no guides at the moment
