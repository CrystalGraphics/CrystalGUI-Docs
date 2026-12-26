package com.example.longshore;

import com.crystalgraphics.svg.element.SvgShape;
import com.crystalgui.core.signal.Connection;
import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.text.UIText;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/** The chosen good: what it is, what it costs, and how it got there. */
final class Story extends UIElement {

    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH);
    private static final DateTimeFormatter MONTH = DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH);
    private static final int WIDE = 376;
    private static final int TALL = 190;

    private final UIElement photo = Ui.box("photo");
    private final UIText name = Ui.text("title", "");
    private final UIText where = Ui.text("market", "");
    private final UIText price = Ui.text("now", "");
    private final UIText change = Ui.text("since", "");
    private final UIText unit = Ui.text("unit", "");
    private final Line line = new Line(WIDE, TALL, true);
    private final SvgShape cursor = SvgShape.line(0, 0, 0, TALL).addClass("cursor");
    private final SvgShape dot = SvgShape.circle(0, 0, 4.5f).addClass("dot");
    private final UIText top = Ui.text("scale", "");
    private final UIText bottom = Ui.text("scale", "");
    private final UIElement months = Ui.box("months");
    private final UIElement chart;
    private final UIElement held = Ui.box("held");
    private final UIText total = Ui.text("gain", "");
    private final SvgShape[] bought = new SvgShape[3];
    private Good good;
    private Connection prices;
    /** The day the pointer is on, or -1. */
    private int read = -1;

    Story() {
        addClass("story");
        line.drawing.append(cursor);
        for (int i = 0; i < bought.length; i++) {
            bought[i] = SvgShape.circle(0, 0, 4).addClass("bought");
            line.drawing.append(bought[i]);
        }
        line.drawing.append(dot);
        chart = Ui.box("chart", line);
        photo.append(Ui.box("shade"), name, where);
        append(photo, Ui.box("figures", price, Ui.box("beside", change, unit)), top, chart, bottom, months, Ui.box("holding", Ui.text("", "What you hold"), total), held);
        chart.onMouseMove.connect(move -> {
            float across = chart.toLocal(move.getPosition().x(), move.getPosition().y()).x / chart.box().width();
            read = line.dayAt(across);
            follow();
        });
        chart.onMouseLeave.connect(left -> {
            read = -1;
            follow();
        });
    }

    void show(Good shown) {
        if (prices != null) {
            prices.disconnect();
        }
        if (good != null) {
            photo.removeClass("photo-" + good.id);
        }
        good = shown;
        prices = good.onPrice.connect(this::sale);
        read = -1;
        photo.addClass("photo-" + good.id);
        name.setText(good.name);
        where.setText(good.where);
        unit.setText(good.unit);
        months.removeAll();
        // Each name starts where its month does
        for (int day = 1; day < Good.DAYS; day++) {
            if (dateOf(day).getMonth() != dateOf(day - 1).getMonth()) {
                UIText month = Ui.text("", dateOf(day).format(MONTH));
                month.setVariable("--from", day * 100f / (Good.DAYS - 1) + "%");
                months.append(month);
            }
        }
        // The same animation under two names, so each good starts it again
        toggleClass("other", !hasClass("other"));
        sale();
    }

    private void sale() {
        follow();
        followHeld();
    }

    private void follow() {
        line.show(good.days, Good.DAYS, good.low, good.high);
        int day = read < 0 ? Good.DAYS - 1 : read;
        double at = good.days[day];
        cursor.x1((float) line.x(day)).x2((float) line.x(day));
        dot.cx((float) line.x(day)).cy((float) line.y(at));
        toggleClass("reading", read >= 0);
        toggleClass("down", good.change() < 0);
        price.setText(good.write(at));
        change.setText(read < 0 ? good.writeChange() + "  " + good.writePercent() : dateOf(day).format(DAY));
        top.setText(good.write(line.high));
        bottom.setText(good.write(line.low));
    }

    private void followHeld() {
        held.removeAll();
        double all = 0;
        for (int i = 0; i < bought.length; i++) {
            if (i >= good.held.length) {
                bought[i].r(0).cx((float) line.x(Good.DAYS - 1)).cy((float) line.y(good.price()));
                continue;
            }
            int then = good.held[i][0];
            double paid = good.days[then];
            int contracts = good.held[i][1];
            bought[i].cx((float) line.x(then)).cy((float) line.y(paid)).r(4);
            double made = good.gain(paid, contracts);
            all += made;
            UIText gain = dollars(Ui.text("gain", ""), made);
            held.append(Ui.text("", dateOf(then).format(DAY)), Ui.text("count", contracts + (contracts == 1 ? " contract" : " contracts")),
                    Ui.text("paid", good.write(paid)), gain);
        }
        dollars(total, all);
    }

    private static UIText dollars(UIText text, double made) {
        text.toggleClass("loss", made < 0);
        return text.setText((made < 0 ? "\u2212$" : "+$") + String.format(Locale.ROOT, "%,.0f", Math.abs(made)));
    }

    /** Markets are shut at weekends, so five of their days are a week. */
    private static LocalDate dateOf(int day) {
        LocalDate today = LocalDate.of(2026, 12, 18);
        int back = Good.DAYS - 1 - day;
        return today.minusDays(back / 5 * 7L + back % 5);
    }
}
