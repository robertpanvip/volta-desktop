package com.intellij.openapi.actionSystem;

import java.util.ArrayList;
import java.util.List;

public class DefaultActionGroup extends ActionGroup {
    private final List<AnAction> actions = new ArrayList<>();

    public DefaultActionGroup() {
        super();
    }

    public DefaultActionGroup(String shortName) {
        super(shortName);
    }

    @Override
    public AnAction[] getChildren(AnActionEvent e) {
        return actions.toArray(new AnAction[0]);
    }

    public void add(AnAction action) {
        actions.add(action);
    }

    public void addAll(ActionGroup group) {
        for (AnAction action : group.getChildren(null)) {
            actions.add(action);
        }
    }

    public void addSeparator() {
        actions.add(new Separator());
    }

    public void remove(AnAction action) {
        actions.remove(action);
    }

    public void removeAll() {
        actions.clear();
    }

    public int getChildrenCount() {
        return actions.size();
    }

    public static class Separator extends AnAction {
        public Separator() {
        }

        public Separator(String text) {
            super(text);
        }

        @Override
        public void actionPerformed(AnActionEvent e) {
        }
    }
}
