package com.intellij.openapi.actionSystem;

public class AnActionEvent {
    private final DataContext dataContext;

    public AnActionEvent() {
        this.dataContext = null;
    }

    public AnActionEvent(DataContext dataContext) {
        this.dataContext = dataContext;
    }

    public DataContext getDataContext() {
        return dataContext;
    }
}
