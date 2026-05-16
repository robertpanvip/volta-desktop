package com.intellij.openapi.project;

import java.io.File;

public class DefaultProject implements Project {
    private final String name;
    private final String basePath;
    private final File baseDir;
    private boolean open;
    private boolean initialized;

    public DefaultProject(String name, String basePath) {
        this.name = name;
        this.basePath = basePath;
        this.baseDir = new File(basePath);
        this.open = true;
        this.initialized = true;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getBasePath() {
        return basePath;
    }

    @Override
    public File getBaseDir() {
        return baseDir;
    }

    @Override
    public boolean isOpen() {
        return open;
    }

    @Override
    public boolean isInitialized() {
        return initialized;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public void setInitialized(boolean initialized) {
        this.initialized = initialized;
    }
}
