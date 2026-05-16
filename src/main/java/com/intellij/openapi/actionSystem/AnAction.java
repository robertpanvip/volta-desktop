package com.intellij.openapi.actionSystem;

import javax.swing.*;

public abstract class AnAction {
    private String text;
    private String description;
    private Icon icon;

    public AnAction() {
    }

    public AnAction(String text) {
        this.text = text;
    }

    public AnAction(String text, String description, Icon icon) {
        this.text = text;
        this.description = description;
        this.icon = icon;
    }

    public abstract void actionPerformed(AnActionEvent e);

    public void update(AnActionEvent e) {
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Icon getIcon() {
        return icon;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }
}
