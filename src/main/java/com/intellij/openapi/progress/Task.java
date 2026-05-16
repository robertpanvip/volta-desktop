package com.intellij.openapi.progress;

import com.intellij.openapi.project.Project;

public abstract class Task {
    private final Project myProject;
    private final String myTitle;
    private final boolean myCanBeCancelled;

    public Task(Project project, String title, boolean canBeCancelled) {
        this.myProject = project;
        this.myTitle = title;
        this.myCanBeCancelled = canBeCancelled;
    }

    public Project getProject() {
        return myProject;
    }

    public String getTitle() {
        return myTitle;
    }

    public boolean isCancellable() {
        return myCanBeCancelled;
    }

    public abstract void run(ProgressIndicator indicator);

    public static abstract class Backgroundable extends Task {
        public Backgroundable(Project project, String title) {
            super(project, title, true);
        }

        public Backgroundable(Project project, String title, boolean canBeCancelled) {
            super(project, title, canBeCancelled);
        }
    }

    public static abstract class Modal extends Task {
        public Modal(Project project, String title) {
            super(project, title, true);
        }

        public Modal(Project project, String title, boolean canBeCancelled) {
            super(project, title, canBeCancelled);
        }
    }
}
