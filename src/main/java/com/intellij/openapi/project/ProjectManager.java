package com.intellij.openapi.project;

import java.util.concurrent.atomic.AtomicReference;

public abstract class ProjectManager {
    private static final AtomicReference<ProjectManager> INSTANCE = new AtomicReference<>();

    protected ProjectManager() {
    }

    public static ProjectManager getInstance() {
        if (INSTANCE.get() == null) {
            synchronized (ProjectManager.class) {
                if (INSTANCE.get() == null) {
                    INSTANCE.set(new DefaultProjectManager());
                }
            }
        }
        return INSTANCE.get();
    }

    public abstract Project[] getOpenProjects();

    public static class DefaultProjectManager extends ProjectManager {
        private Project[] openProjects = new Project[0];

        @Override
        public Project[] getOpenProjects() {
            return openProjects;
        }

        public void setOpenProjects(Project... projects) {
            this.openProjects = projects;
        }
    }
}
