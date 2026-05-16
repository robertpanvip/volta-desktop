package com.intellij.icons;

import javax.swing.*;
import java.awt.*;

public class AllIcons {
    public static class Actions {
        public static final Icon Checked = new SimpleIcon('\u2713', Color.GREEN);
        public static final Icon DeleteTagHover = new SimpleIcon('\u00D7', Color.RED);
        public static final Icon Delete = new SimpleIcon('\u00D7', Color.GRAY);
        public static final Icon Add = new SimpleIcon('+', Color.GREEN);
        public static final Icon Remove = new SimpleIcon('-', Color.RED);
        public static final Icon Edit = new SimpleIcon('\u270E', Color.BLUE);
    }

    public static class General {
        public static final Icon Add = Actions.Add;
        public static final Icon Remove = Actions.Remove;
        public static final Icon Edit = Actions.Edit;
    }

    public static class Ide {
        public static final Icon CheckboxSelected = Actions.Checked;
    }

    private static class SimpleIcon implements Icon {
        private final char symbol;
        private final Color color;
        private final int size;

        public SimpleIcon(char symbol, Color color) {
            this(symbol, color, 16);
        }

        public SimpleIcon(char symbol, Color color, int size) {
            this.symbol = symbol;
            this.color = color;
            this.size = size;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(color);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, size));
            FontMetrics fm = g2.getFontMetrics();
            int charWidth = fm.charWidth(symbol);
            int charHeight = fm.getAscent();
            g2.drawString(String.valueOf(symbol), x + (size - charWidth) / 2, y + (size + charHeight) / 2 - fm.getDescent());
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }
    }
}
