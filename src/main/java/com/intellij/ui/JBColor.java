package com.intellij.ui;

import java.awt.Color;

public class JBColor extends Color {
    private final Color myLight;
    private final Color myDark;

    public JBColor(int rgbLight, int rgbDark) {
        super(rgbLight);
        this.myLight = new Color(rgbLight);
        this.myDark = new Color(rgbDark);
    }

    public JBColor(Color light, Color dark) {
        super(light.getRGB());
        this.myLight = light;
        this.myDark = dark;
    }

    public static JBColor foreground = new JBColor(Color.BLACK, Color.WHITE);
    public static JBColor background = new JBColor(Color.WHITE, Color.DARK_GRAY);
    public static JBColor gray = new JBColor(0x808080, 0x808080);
    public static JBColor border = new JBColor(0xCECECE, 0x515151);
    public static JBColor RED = new JBColor(Color.RED, new Color(0xFF6B68));
    public static JBColor GREEN = new JBColor(Color.GREEN, new Color(0x499C54));
    public static JBColor BLUE = new JBColor(Color.BLUE, new Color(0x59A8FF));
    public static JBColor CYAN = new JBColor(Color.CYAN, new Color(0x57A0A0));
    public static JBColor MAGENTA = new JBColor(Color.MAGENTA, new Color(0xC070C0));
    public static JBColor ORANGE = new JBColor(Color.ORANGE, new Color(0xC07030));
    public static JBColor PINK = new JBColor(Color.PINK, new Color(0xC0707C));
    public static JBColor YELLOW = new JBColor(Color.YELLOW, new Color(0xB0B060));

    public Color getLight() {
        return myLight;
    }

    public Color getDark() {
        return myDark;
    }
}
