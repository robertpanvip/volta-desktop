package com.intellij.util.ui;

import java.awt.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public class JBUI {
    private static int scaleFactor = 1;

    public static void setScaleFactor(int factor) {
        scaleFactor = factor;
    }

    public static int scale(int size) {
        return size * scaleFactor;
    }

    public static float scale(float size) {
        return size * scaleFactor;
    }

    public static Insets emptyInsets() {
        return new Insets(0, 8, 0, 8);
    }

    public static Insets insets(int top, int left, int bottom, int right) {
        return new Insets(scale(top), scale(left), scale(bottom), scale(right));
    }

    public static class Borders {
        public static Border empty() {
            return new EmptyBorder(0, 0, 0, 0);
        }

        public static Border empty(int top, int left, int bottom, int right) {
            return new EmptyBorder(scale(top), scale(left), scale(bottom), scale(right));
        }
    }

    public static class Fonts {
        public static int label() {
            return scale(12);
        }

        public static int menu() {
            return scale(12);
        }

        public static int small() {
            return scale(11);
        }
    }
}
