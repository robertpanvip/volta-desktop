package com.intellij.openapi.progress;

public interface ProgressIndicator {
    void start();
    void stop();
    boolean isRunning();

    void setIndeterminate(boolean indeterminate);
    boolean isIndeterminate();

    void setFraction(double fraction);
    double getFraction();

    void setText(String text);
    String getText();

    void setText2(String text);
    String getText2();

    boolean isCanceled();
    void cancel();

    void checkCanceled() throws ProcessCanceledException;

    void pushState();
    void popState();

    boolean isModal();
}
