package com.intellij.ui;

import javax.swing.*;
import java.awt.*;

public class ToolbarDecorator {
    private JComponent myComponent;
    private Runnable myAddAction;
    private Runnable myRemoveAction;
    private Runnable myEditAction;
    private boolean myUpDownEnabled = true;

    private ToolbarDecorator(JComponent component) {
        this.myComponent = component;
    }

    public static ToolbarDecorator createDecorator(JComponent component) {
        return new ToolbarDecorator(component);
    }

    public ToolbarDecorator setAddAction(Runnable action) {
        this.myAddAction = action;
        return this;
    }

    public ToolbarDecorator setRemoveAction(Runnable action) {
        this.myRemoveAction = action;
        return this;
    }

    public ToolbarDecorator setEditAction(Runnable action) {
        this.myEditAction = action;
        return this;
    }

    public ToolbarDecorator disableUpDownActions() {
        this.myUpDownEnabled = false;
        return this;
    }

    public JPanel createPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel toolbarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));

        if (myAddAction != null) {
            JButton addButton = new JButton("+");
            addButton.setToolTipText("Add");
            addButton.addActionListener(e -> myAddAction.run());
            toolbarPanel.add(addButton);
        }

        if (myRemoveAction != null) {
            JButton removeButton = new JButton("-");
            removeButton.setToolTipText("Remove");
            removeButton.addActionListener(e -> myRemoveAction.run());
            toolbarPanel.add(removeButton);
        }

        if (myEditAction != null) {
            JButton editButton = new JButton("Edit");
            editButton.addActionListener(e -> myEditAction.run());
            toolbarPanel.add(editButton);
        }

        if (myUpDownEnabled) {
            JButton upButton = new JButton("Up");
            upButton.setToolTipText("Move Up");
            toolbarPanel.add(upButton);

            JButton downButton = new JButton("Down");
            downButton.setToolTipText("Move Down");
            toolbarPanel.add(downButton);
        }

        panel.add(toolbarPanel, BorderLayout.NORTH);
        panel.add(myComponent, BorderLayout.CENTER);

        return panel;
    }

    public static class AnActionButton {
    }
}
