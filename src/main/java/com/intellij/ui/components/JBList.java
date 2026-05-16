package com.intellij.ui.components;

import javax.swing.*;
import java.util.List;
import java.util.Vector;

public class JBList<T> extends JList<T> {
    public JBList() {
        super();
    }

    public JBList(T[] listData) {
        super(listData);
    }

    public JBList(Vector<T> listData) {
        super(listData);
    }

    public JBList(ListModel<T> dataModel) {
        super(dataModel);
    }

    public JBList(List<T> items) {
        super((Vector<T>) new Vector<>(items));
    }
}
