package com.intellij.openapi.wm;

import org.jetbrains.annotations.NotNull;

public interface StatusBarWidget {
    @NotNull
    String ID();

    void install(@NotNull StatusBar statusBar);

    void dispose();

    interface CustomStatusBarWidget extends StatusBarWidget {
        @NotNull
        javax.swing.JComponent getComponent();
    }

    interface TextEditorBasedWidget extends StatusBarWidget {
    }

    interface MultiNodeWidget extends StatusBarWidget {
    }

    interface WidgetPresentation {
    }
}
