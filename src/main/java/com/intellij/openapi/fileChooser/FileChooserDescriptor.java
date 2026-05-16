package com.intellij.openapi.fileChooser;

public class FileChooserDescriptor {
    private final boolean myChooseFiles;
    private final boolean myChooseFolders;
    private final boolean myChooseJars;
    private final boolean myChooseJarsAsFiles;
    private final boolean myChooseJarContents;
    private final boolean myChooseMultiple;
    private String myTitle;
    private String myDescription;

    public FileChooserDescriptor(
            boolean chooseFiles,
            boolean chooseFolders,
            boolean chooseJars,
            boolean chooseJarsAsFiles,
            boolean chooseJarContents,
            boolean chooseMultiple
    ) {
        this.myChooseFiles = chooseFiles;
        this.myChooseFolders = chooseFolders;
        this.myChooseJars = chooseJars;
        this.myChooseJarsAsFiles = chooseJarsAsFiles;
        this.myChooseJarContents = chooseJarContents;
        this.myChooseMultiple = chooseMultiple;
    }

    public FileChooserDescriptor(boolean chooseFiles, boolean chooseFolders) {
        this(chooseFiles, chooseFolders, false, false, false, false);
    }

    public boolean isChooseFiles() { return myChooseFiles; }
    public boolean isChooseFolders() { return myChooseFolders; }
    public boolean isChooseJars() { return myChooseJars; }
    public boolean isChooseJarsAsFiles() { return myChooseJarsAsFiles; }
    public boolean isChooseJarContents() { return myChooseJarContents; }
    public boolean isChooseMultiple() { return myChooseMultiple; }

    public FileChooserDescriptor withTitle(String title) {
        this.myTitle = title;
        return this;
    }

    public FileChooserDescriptor withDescription(String description) {
        this.myDescription = description;
        return this;
    }

    public String getTitle() { return myTitle; }
    public String getDescription() { return myDescription; }
}
