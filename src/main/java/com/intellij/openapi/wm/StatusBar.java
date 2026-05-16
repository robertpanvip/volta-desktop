package com.intellij.openapi.wm;

import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public interface StatusBar {
    void addWidget(@NotNull StatusBarWidget widget);

    void addWidget(@NotNull StatusBarWidget widget, @NotNull String anchor);

    void removeWidget(@NotNull String id);

    void updateWidget(@NotNull String id);

    StatusBarWidget getWidget(@NotNull String id);

    void dispose();

    JComponent getComponent();

    void setInfo(String s);

    public static class DefaultStatusBar implements StatusBar {
        private final JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0)) {
            {
                setOpaque(false);
            }
        };
        private final List<StatusBarWidget> widgets = new ArrayList<>();

        public DefaultStatusBar() {
            panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        }

        @Override
        public void addWidget(@NotNull StatusBarWidget widget) {
            widgets.add(widget);
            if (widget instanceof CustomStatusBarWidget) {
                JComponent comp = ((CustomStatusBarWidget) widget).getComponent();
                if (comp != null) {
                    panel.add(comp);
                }
            }
        }

        @Override
        public void addWidget(@NotNull StatusBarWidget widget, @NotNull String anchor) {
            addWidget(widget);
        }

        @Override
        public void removeWidget(@NotNull String id) {
            widgets.removeIf(w -> w.ID().equals(id));
        }

        @Override
        public void updateWidget(@NotNull String id) {
        }

        @Override
        public StatusBarWidget getWidget(@NotNull String id) {
            return widgets.stream().filter(w -> w.ID().equals(id)).findFirst().orElse(null);
        }

        @Override
        public void dispose() {
            widgets.forEach(StatusBarWidget::dispose);
            widgets.clear();
        }

        @Override
        public JComponent getComponent() {
            return panel;
        }

        @Override
        public void setInfo(String s) {
        }
    }
}
