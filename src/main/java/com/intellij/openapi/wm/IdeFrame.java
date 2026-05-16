package com.intellij.openapi.wm;

import com.intellij.openapi.project.Project;

import java.awt.*;

public interface IdeFrame {
    Project getProject();
    javax.swing.JComponent getComponent();
    Window getWindow();
}
