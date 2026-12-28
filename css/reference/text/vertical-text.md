---
title: "Vertical text: writing-mode and text-orientation"
description: Write text up or down the side of something, such as a tab, a book's spine, a sign or a Japanese poem.
sidebar_position: 10
kind: reference
---

# Vertical text: writing-mode and text-orientation

<!-- remake: python tools/studio/studio.py take css/reference/text/vertical-text -->

Look at the books on a shelf. Their titles run down the spine, because a spine is tall and thin. **Vertical text does the
same in your UI: its lines run up or down instead of across.** Japanese and Chinese are often written that way too, in
columns that start on the right.

<p><img src="../../../images/css/reference/text/vertical-text/overview.avif" alt="Four cards. A Japanese poem in three columns that read from the right, with a red seal. A panel with two tabs up its left side, Quests in gold and Map in grey, reading upwards. Five books on a shelf, with Dragons, Wolves, Redstone, Potions and Old maps down their spines. Two neon signs at night: HOTEL in pink, one upright letter under another, and a blue one in Japanese" width="760"></p>

<details>
<summary>The CSS in this picture</summary>

These are the lines that turn the text. The rest is colours, sizes and glows:

```css
.poem { writing-mode: vertical-rl; height: 200px; font-size: 30px; line-height: 1.7; }

.tab text { writing-mode: sideways-lr; }

.book text { writing-mode: sideways-rl; }

.sign text { writing-mode: vertical-rl; text-orientation: upright; }
.open text { writing-mode: vertical-rl; }
```

</details>

Any `UIText` can be vertical. This is the first tab:

```java
UIElement tab = new UIElement();
tab.addClass("tab");
tab.append(new UIText("Quests"));
```

```css
.tab text {
    writing-mode: sideways-lr;
}
```

**Why not turn it with [rotate](../motion/transforms.md#rotate)?** `rotate` only turns how the text is drawn. The layout
still leaves room for a wide, short label, so it hangs over whatever is beside it. With `writing-mode`, the label really is
tall and thin, and everything around it makes room for that.

| Property | What it does |
|---|---|
| [writing-mode](#writing-mode) | chooses which way lines run, and where the next line goes |
| [text-orientation](#text-orientation) | says which characters stand upright in a vertical line |

Both are inherited, so you can put them on a container.

---

## writing-mode

Chooses which way lines of text run, and which side the next line goes on.

```css
.poem {
    writing-mode: vertical-rl;
}
```

Each card has two lines, *Moon 月* and then *Wolf 狼*. Look at where *Wolf* is, and at which way up 月 is:

<p><img src="../../../images/css/reference/text/vertical-text/writing-mode.avif" alt="The same two lines five times. horizontal-tb: across, with Wolf under Moon. vertical-rl: down, with Wolf to the left of Moon and the Japanese characters upright. vertical-lr: the same, with Wolf to the right. sideways-rl: down, with Wolf to the left and every character lying on its side. sideways-lr: up, with Wolf to the right and every character lying on its side" width="760"></p>

<details>
<summary>The CSS in this picture</summary>

```css
.card {
    display: flex;
    box-sizing: border-box;
    width: 240px; height: 190px;
    align-items: center; justify-content: center;
    background: #475569;
}

.words {
    padding: 6px 10px;
    border-radius: 10px;
    background: #334155;
    color: #f8fafc; font-size: 30px; line-height: 1.4;
}
```

</details>

**Values**

| Value | Lines run | The next line goes | Good for | Try |
|---|---|---|---|---|
| `horizontal-tb` | across | below | ordinary text | `writing-mode: horizontal-tb` |
| `vertical-rl` | down | to the left | Japanese and Chinese, which stay upright | `writing-mode: vertical-rl` |
| `vertical-lr` | down | to the right | the same, in columns that read from the left | `writing-mode: vertical-lr` |
| `sideways-rl` | down, with every character on its side | to the left | a book's spine, or a tab on the right | `writing-mode: sideways-rl` |
| `sideways-lr` | up, with every character on its side | to the right | a tab on the left, or the name of a chart's axis | `writing-mode: sideways-lr` |

`tb`, `rl` and `lr` say which way the lines stack up: *top to bottom*, *right to left* and *left to right*.

**On a container, everything in it turns.** A [flex-direction](../layout/basics/flexbox.md#flex-direction) of `row` goes
the way lines run, so in a vertical container a row goes down:

<p><img src="../../../images/css/reference/text/vertical-text/container.avif" alt="A menu of three brown buttons, Play, Load and Quit, twice. With horizontal-tb, they're side by side. With vertical-rl, they're one below another, and their words run down" width="760"></p>

<details>
<summary>The CSS in this picture</summary>

```css
.menu {
    display: flex; flex-direction: row;
    gap: 10px; padding: 12px;
    border-radius: 12px;
    background: #1e293b;
}

.item {
    padding: 8px 14px;
    border-radius: 8px;
    background: #8c6a2f;
}
```

</details>

**How it combines:** [width](../layout/basics/size.md#width) is still how wide the element is on the screen, and
[height](../layout/basics/size.md#height) how tall. So give a vertical text a `height` to say where its lines wrap.
[text-align](lines-and-wrapping.md#text-align) lines text up along its line, so `start` is where
the line begins: the top, or the bottom with `sideways-lr`.
[Logical names](../logical-properties.md), such as `margin-inline-start`, turn too. Pictures stay upright. At the moment,
text boxes and the code editor still write across.

**Default:** `horizontal-tb` · **Inherited:** yes · **Animates:** no

**Used in:** no guides at the moment

---

## text-orientation

Says which characters stand upright in a vertical line, and which lie on their side.

```css
.sign text {
    writing-mode: vertical-rl;
    text-orientation: upright;
}
```

The same words in a `vertical-rl` line. Look at 月, then at the letters:

<p><img src="../../../images/css/reference/text/vertical-text/text-orientation.avif" alt="A Japanese character, the word Moon and a 7 in a vertical line, three times. With mixed, the Japanese character is upright, and Moon 7 lies on its side. With upright, each of them stands upright, one under another. With sideways, all of them lie on their side" width="760"></p>

<details>
<summary>The CSS in this picture</summary>

```css
.words {
    writing-mode: vertical-rl;
    padding: 10px 6px;
    border-radius: 10px;
    background: #334155;
    color: #f8fafc; font-size: 24px; line-height: 1.4;
}
```

</details>

**Values**

| Value | What stands upright | Try |
|---|---|---|
| `mixed` | Japanese, Chinese and Korean characters, and emoji. Other letters and numbers lie on their side | `text-orientation: mixed` |
| `upright` | everything, one character under another, as on a hotel's sign. It takes a lot more room | `text-orientation: upright` |
| `sideways` | nothing | `text-orientation: sideways` |
| `sideways-right` | an old name for `sideways` | `text-orientation: sideways-right` |

**How it combines:** it only changes text with a [writing-mode](#writing-mode) of `vertical-rl` or `vertical-lr`.

**Default:** `mixed` · **Inherited:** yes · **Animates:** no

**Used in:** no guides at the moment
