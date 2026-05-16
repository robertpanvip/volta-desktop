package com.intellij.openapi.actionSystem.impl;

import com.intellij.openapi.actionSystem.DataContext;
import com.intellij.openapi.project.Project;

import java.util.HashMap;
import java.util.Map;

public class SimpleDataContext implements DataContext {
    private final Map<String, Object> data = new HashMap<>();

    public SimpleDataContext() {
    }

    public SimpleDataContext(Project project) {
        data.put("project", project);
    }

    @Override
    public Object getData(String dataId) {
        return data.get(dataId);
    }

    public static SimpleDataContext getProjectContext(Project project) {
        return new SimpleDataContext(project);
    }

    public SimpleDataContext set(String dataId, Object value) {
        data.put(dataId, value);
        return this;
    }
}
