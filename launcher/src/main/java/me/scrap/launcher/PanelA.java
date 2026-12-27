package me.scrap.launcher;

import javax.swing.*;
import java.awt.*;
import java.lang.annotation.Documented;
import java.util.HashMap;
import java.util.Map;

public class PanelA extends JPanel {
    private final Map<Component, Rectangle> spots = new HashMap<>();

    public PanelA() {
        super(null);
        setPreferredSize(new Dimension(500, 500));
    }
    public PanelA(Dimension preferredSize) {
        super(null);
        setPreferredSize(preferredSize);
    }

    void place(Component c, int x, int y, int w, int h) {
        spots.put(c, new Rectangle(x, y, w, h));
        add(c);
    }

    public void placeTopLeft(Component c, int marginLeft, int marginTop, int w, int h) {
        place(c, marginLeft, marginTop, w, h);
    }

    public void placeTopRight(Component c, int marginRight, int marginTop, int w, int h) {
        place(c, 100 - w - marginRight, marginTop, w, h);
    }

    public void placeBottomRight(Component c, int marginRight, int marginBottom, int w, int h) {
        place(c, 100 - w - marginRight, 100 - h - marginBottom, w, h);
    }

    public void placeBottomLeft(Component c, int marginLeft, int marginBottom, int w, int h) {
        place(c, marginLeft, 100 - h - marginBottom, w, h);
    }

    public void placeCenterX(Component c, int y, int w, int h) {
        place(c, (100 - w) / 2, y, w, h);
    }


    public void placeBelow(Component c, Component target, int gap, int w, int h) {
        Rectangle r = spots.get(target);
        place(c, r.x, r.y + r.height + gap, w, h);
    }

    public void placeBelow(Component c, Component target, int gap) {
        Rectangle r = spots.get(target);
        place(c, r.x, r.y + r.height + gap, r.width, r.height);
    }

    public void placeAbove(Component c, Component target, int gap, int w, int h) {
        Rectangle r = spots.get(target);
        place(c, r.x, r.y - h - gap, w, h);
    }

    public void placeAbove(Component c, Component target, int gap) {
        Rectangle r = spots.get(target);
        place(c, r.x, r.y - r.height - gap, r.width, r.height);
    }

    public void placeRightOf(Component c, Component target, int gap, int w, int h) {
        Rectangle r = spots.get(target);
        place(c, r.x + r.width + gap, r.y, w, h);
    }

    public void placeLeftOf(Component c, Component target, int gap, int w, int h) {
        Rectangle r = spots.get(target);
        place(c, r.x - w - gap, r.y, w, h);
    }

    @Override
    public void doLayout() {
        spots.forEach((c, r) -> c.setBounds(
                r.x * getWidth() / 100,
                r.y * getHeight() / 100,
                r.width * getWidth() / 100,
                r.height * getHeight() / 100
        ));
    }
    //@Override
    //public void doLayout() {
    //    int side = Math.min(getWidth(), getHeight());
    //    int left = (getWidth() - side) / 2;
    //    int top = (getHeight() - side) / 2;
    //    spots.forEach((c, r) -> c.setBounds(
    //            left + r.x * side / 100,
    //            top  + r.y * side / 100,
    //            r.width  * side / 100,
    //            r.height * side / 100
    //    ));
    //}

    @Override
    public void remove(Component c) {
        spots.remove(c);
        super.remove(c);
    }
}
