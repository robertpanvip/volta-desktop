package com.intellij.openapi.actionSystem;

import javax.swing.*;

public abstract class ActionGroup extends AnAction {
    public ActionGroup() {
        super();
    }

    public ActionGroup(String text) {
        super(text);
    }

    public ActionGroup(String text, String description, Icon icon) {
        super(text, description, icon);
    }

    public abstract AnAction[] getChildren(AnActionEvent e);

    public boolean isPopup() {
        return true;
    }

    @Override
    public void actionPerformed(AnActionEvent e) {
    }
}
