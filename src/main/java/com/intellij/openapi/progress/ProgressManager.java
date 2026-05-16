package com.intellij.openapi.progress;

import javax.swing.*;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ProgressManager {
    private static final AtomicReference<ProgressManager> INSTANCE = new AtomicReference<>();

    protected ProgressManager() {
    }

    public static ProgressManager getInstance() {
        if (INSTANCE.get() == null) {
            synchronized (ProgressManager.class) {
                if (INSTANCE.get() == null) {
                    INSTANCE.set(new DefaultProgressManager());
                }
            }
        }
        return INSTANCE.get();
    }

    public abstract void run(Task task);

    public static class DefaultProgressManager extends ProgressManager {
        @Override
        public void run(Task task) {
            ProgressIndicator indicator = new DefaultProgressIndicator();
            if (task instanceof Task.Backgroundable) {
                new Thread(() -> {
                    try {
                        indicator.start();
                        task.run(indicator);
                    } finally {
                        indicator.stop();
                    }
                }, "BackgroundTask: " + task.getTitle()).start();
            } else {
                try {
                    indicator.start();
                    task.run(indicator);
                } finally {
                    indicator.stop();
                }
            }
        }
    }

    public static class DefaultProgressIndicator implements ProgressIndicator {
        private boolean running = false;
        private boolean indeterminate = true;
        private double fraction = 0.0;
        private String text = "";
        private String text2 = "";
        private boolean canceled = false;

        @Override
        public void start() {
            running = true;
        }

        @Override
        public void stop() {
            running = false;
        }

        @Override
        public boolean isRunning() {
            return running;
        }

        @Override
        public void setIndeterminate(boolean indeterminate) {
            this.indeterminate = indeterminate;
        }

        @Override
        public boolean isIndeterminate() {
            return indeterminate;
        }

        @Override
        public void setFraction(double fraction) {
            this.fraction = fraction;
        }

        @Override
        public double getFraction() {
            return fraction;
        }

        @Override
        public void setText(String text) {
            this.text = text;
        }

        @Override
        public String getText() {
            return text;
        }

        @Override
        public void setText2(String text) {
            this.text2 = text;
        }

        @Override
        public String getText2() {
            return text2;
        }

        @Override
        public boolean isCanceled() {
            return canceled;
        }

        @Override
        public void cancel() {
            this.canceled = true;
        }

        @Override
        public void checkCanceled() throws ProcessCanceledException {
            if (canceled) {
                throw new ProcessCanceledException();
            }
        }

        @Override
        public void pushState() {
        }

        @Override
        public void popState() {
        }

        @Override
        public boolean isModal() {
            return false;
        }
    }
}
