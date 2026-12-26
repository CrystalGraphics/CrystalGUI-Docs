package com.example.longshore;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.input.FocusPolicy;
import com.crystalgui.widget.text.UIText;

import java.util.Locale;

/** One good's line in the table. Its columns are the whole table's, so every group lines up. */
final class GoodRow extends UIElement {

    private final Good good;
    private final Line month = new Line(108, 24, false);
    private final UIText price = Ui.text("price", "");
    private final UIText change = Ui.text("change", "");
    private final UIText percent = Ui.text("percent", "");
    private final UIElement range = Ui.box("range", Ui.box("mark"));
    private final UIText sold = Ui.text("sold", "");
    /** Goes up with each sale, so an older sale's flash never ends a newer one's. */
    private int sales;

    GoodRow(Good good, Runnable choose) {
        this.good = good;
        addClass("row");
        month.addClass("month");
        append(Ui.box("name", Ui.box("swatch photo-" + good.id), Ui.text("what", good.name), Ui.text("where", good.where)),
                month, price, change, percent, range, sold);
        setFocusPolicy(FocusPolicy.CLICK);
        onMouseDown.connect(press -> choose.run());
        good.onPrice.connect(this::sale);
        follow();
    }

    private void sale() {
        follow();
        int sale = ++sales;
        toggleClass("rose", good.went > 0);
        toggleClass("fell", good.went < 0);
        document().scheduler().after(this, 0.5, () -> {
            if (sale == sales) {
                removeClass("rose");
                removeClass("fell");
            }
        });
    }

    private void follow() {
        toggleClass("down", good.change() < 0);
        month.show(good.days, 30);
        price.setText(good.write(good.price()));
        change.setText(good.writeChange());
        percent.setText(good.writePercent());
        sold.setText(String.format(Locale.ROOT, "%,d", good.sold));
        range.setVariable("--at", String.format(Locale.ROOT, "%.3f", (good.price() - good.low) / (good.high - good.low)));
    }
}
