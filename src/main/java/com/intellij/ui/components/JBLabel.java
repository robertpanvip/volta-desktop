package com.intellij.ui.components;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class JBLabel extends JLabel {
    private static final int CORNER_RADIUS = 16;

    public JBLabel() {
        super();
        init();
    }

    public JBLabel(String text) {
        super(text);
        init();
    }

    public JBLabel(Icon icon) {
        super(icon);
        init();
    }

    public JBLabel(String text, Icon icon, int horizontalAlignment) {
        super(text, icon, horizontalAlignment);
        init();
    }

    private void init() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int width = getWidth();
        int height = getHeight();
        
        g2.setColor(Color.BLACK);
        g2.fill(new RoundRectangle2D.Double(3, 7, width - 6, height - 14, CORNER_RADIUS, CORNER_RADIUS));
        
        super.paintComponent(g2);
        g2.dispose();
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension pref = super.getPreferredSize();
        pref.height = Math.max(pref.height, 40);
        pref.width = Math.max(pref.width, 100);
        return pref;
    }

    @Override
    public Dimension getMinimumSize() {
        Dimension min = super.getMinimumSize();
        min.height = Math.max(min.height, 40);
        min.width = Math.max(min.width, 100);
        return min;
    }

    public static final int LEFT = SwingConstants.LEFT;
    public static final int RIGHT = SwingConstants.RIGHT;
    public static final int CENTER = SwingConstants.CENTER;
}
