package com.intellij.util.ui;

import javax.swing.*;
import java.awt.*;

public class EmptyIcon implements Icon {
    private final int width;
    private final int height;

    public EmptyIcon(int size) {
        this(size, size);
    }

    public EmptyIcon(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
    }

    @Override
    public int getIconWidth() {
        return width;
    }

    @Override
    public int getIconHeight() {
        return height;
    }

    public static final EmptyIcon ICON_16 = new EmptyIcon(16);
    public static final EmptyIcon ICON_32 = new EmptyIcon(32);
}
