package com.intellij.openapi.wm;

import com.intellij.openapi.project.Project;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public abstract class WindowManager {
    private static final AtomicReference<WindowManager> INSTANCE = new AtomicReference<>();

    protected WindowManager() {
    }

    public static WindowManager getInstance() {
        if (INSTANCE.get() == null) {
            synchronized (WindowManager.class) {
                if (INSTANCE.get() == null) {
                    INSTANCE.set(new DefaultWindowManager());
                }
            }
        }
        return INSTANCE.get();
    }

    public abstract IdeFrame getFrame(Project project);

    public abstract IdeFrame[] getAllFrames();

    public static class DefaultWindowManager extends WindowManager {
        private final Map<Project, IdeFrame> frameMap = new HashMap<>();

        public void registerFrame(Project project, IdeFrame frame) {
            frameMap.put(project, frame);
        }

        @Override
        public IdeFrame getFrame(Project project) {
            return frameMap.get(project);
        }

        @Override
        public IdeFrame[] getAllFrames() {
            return frameMap.values().toArray(new IdeFrame[0]);
        }
    }
}
