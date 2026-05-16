package com.intellij.ui.components.labels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.function.BiConsumer;

public class LinkLabel<T> extends JLabel {
    private BiConsumer<LinkLabel<T>, MouseEvent> myListener;
    private boolean myHovered = false;
    private Color myNormalColor;
    private Color myHoverColor;

    public LinkLabel() {
        super();
        init();
    }

    public LinkLabel(String text) {
        super(text);
        init();
    }

    public LinkLabel(String text, Icon icon) {
        super(text, icon, JLabel.LEFT);
        init();
    }

    public LinkLabel(String text, Icon icon, BiConsumer<LinkLabel<T>, MouseEvent> listener) {
        super(text, icon, JLabel.LEFT);
        this.myListener = listener;
        init();
    }

    private void init() {
        myNormalColor = Color.BLUE;
        myHoverColor = Color.BLUE.darker();
        setForeground(myNormalColor);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (myListener != null) {
                    myListener.accept(LinkLabel.this, e);
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                myHovered = true;
                setForeground(myHoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                myHovered = false;
                setForeground(myNormalColor);
            }
        });
    }

    public void setListener(BiConsumer<LinkLabel<T>, MouseEvent> listener) {
        this.myListener = listener;
    }

    public void setNormalColor(Color color) {
        this.myNormalColor = color;
        if (!myHovered) {
            setForeground(color);
        }
    }

    public void setHoverColor(Color color) {
        this.myHoverColor = color;
        if (myHovered) {
            setForeground(color);
        }
    }
}
