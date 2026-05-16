package com.intellij.openapi.wm;

public interface CustomStatusBarWidget extends StatusBarWidget {
    javax.swing.JComponent getComponent();
}
