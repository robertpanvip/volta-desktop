package com.intellij.openapi.project;

public interface Project {
    String getName();
    String getBasePath();
    java.io.File getBaseDir();
    boolean isOpen();
    boolean isInitialized();
}
