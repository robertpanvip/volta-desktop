package com.intellij.openapi.progress;

public class ProcessCanceledException extends RuntimeException {
    public ProcessCanceledException() {
        super();
    }

    public ProcessCanceledException(String message) {
        super(message);
    }

    public ProcessCanceledException(Throwable cause) {
        super(cause);
    }
}
