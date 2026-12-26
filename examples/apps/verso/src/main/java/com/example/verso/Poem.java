package com.example.verso;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.text.UIText;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

/** One page of the book: who wrote it, what it means in English, and how its words are laid out. */
final class Poem {

    /** Its page's class in the stylesheet, which has its colours and its type. */
    final String id;
    final String poet;
    final String when;
    final String english;
    private final Supplier<UIElement> words;

    private Poem(String id, String poet, String when, String english, Supplier<UIElement> words) {
        this.id = id;
        this.poet = poet;
        this.when = when;
        this.english = english;
        this.words = words;
    }

    UIElement page() {
        return Ui.classes(words.get(), "poem " + id);
    }

    /** All of them are old enough to belong to everybody. The English is this book's own. */
    static final List<Poem> BOOK = Arrays.asList(
            new Poem("hope", "Emily Dickinson", "about 1861", "",
                    () -> lines("\u201cHope\u201d", "is the thing with feathers \u2014", "That perches in the soul \u2014",
                            "And sings the tune without the words \u2014", "And never stops \u2014 at all \u2014")),
            new Poem("pond", "Matsuo Bash\u014d", "1686", "An old pond. A frog leaps in: the sound of water.",
                    () -> columns("\u53e4\u6c60\u3084", "\u86d9\u98db\u3073\u3053\u3080", "\u6c34\u306e\u97f3")),
            new Poem("desert", "al-Mutanabbi", "about 950",
                    "The horses, the night and the desert know me, and the sword and the spear, the paper and the pen.",
                    () -> lines("\u0627\u0644\u062e\u064a\u0644\u064f \u0648\u0627\u0644\u0644\u064a\u0644\u064f \u0648\u0627\u0644\u0628\u064a\u062f\u0627\u0621\u064f \u062a\u0639\u0631\u0641\u0646\u064a",
                            "\u0648\u0627\u0644\u0633\u064a\u0641\u064f \u0648\u0627\u0644\u0631\u0645\u062d\u064f \u0648\u0627\u0644\u0642\u0631\u0637\u0627\u0633\u064f \u0648\u0627\u0644\u0642\u0644\u0645\u064f")),
            new Poem("rain", "Guillaume Apollinaire", "1918",
                    "It\u2019s raining the voices of women. It\u2019s raining you as well. And these rearing clouds. Listen, it\u2019s raining. Listen to the ties fall.",
                    () -> rain("il pleut des voix de femmes", "c\u2019est vous aussi qu\u2019il pleut", "et ces nuages cabr\u00e9s",
                            "\u00e9coute s\u2019il pleut", "\u00e9coute tomber les liens")),
            new Poem("moon", "Li Bai", "about 726",
                    "Bright moonlight before my bed. I took it for frost on the ground. I look up at the bright moon, then down, and think of home.",
                    () -> lines("\u5e8a\u524d\u660e\u6708\u5149", "\u7591\u662f\u5730\u4e0a\u971c", "\u8209\u982d\u671b\u660e\u6708", "\u4f4e\u982d\u601d\u6545\u9109")));

    private static UIElement lines(String... lines) {
        UIElement poem = new UIElement();
        for (int i = 0; i < lines.length; i++) {
            poem.append(turn(Ui.text("line line-" + (i + 1), lines[i]), i));
        }
        return poem;
    }

    /** From top to bottom, and the first column is on the right: each character is an element of its own. */
    private static UIElement columns(String... columns) {
        UIElement poem = new UIElement();
        int turn = 0;
        for (String column : columns) {
            UIElement down = Ui.box("column");
            for (int i = 0; i < column.length(); i++) {
                down.append(turn(Ui.text("glyph", column.substring(i, i + 1)), turn++));
            }
            poem.append(down);
        }
        return poem;
    }

    /** Letters that fall down the page in slanting streams, as the poet had it printed. These are how his five begin. */
    private static UIElement rain(String... streams) {
        UIElement poem = new UIElement();
        for (int s = 0; s < streams.length; s++) {
            UIElement stream = Ui.box("stream");
            stream.setVariable("--stream", "" + s);
            String letters = streams[s];
            for (int i = 0; i < letters.length(); i++) {
                if (letters.charAt(i) == ' ' || letters.charAt(i) == '\u2019') {
                    continue;
                }
                // An apostrophe falls with the letter it follows
                boolean apostrophe = i + 1 < letters.length() && letters.charAt(i + 1) == '\u2019';
                UIText drop = turn(Ui.text("drop", letters.substring(i, apostrophe ? i + 2 : i + 1)), i);
                // A drop never falls quite straight
                drop.setVariable("--sway", "" + (Math.sin(i * 0.5 + s * 1.7) * 9));
                stream.append(drop);
            }
            poem.append(stream);
        }
        return poem;
    }

    /** When it's this one's turn to arrive. */
    private static UIText turn(UIText text, int turn) {
        text.setVariable("--turn", "" + turn);
        return text;
    }
}
