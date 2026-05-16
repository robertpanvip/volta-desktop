package com.intellij.openapi.project;

public abstract class DumbService {
    private static DumbService DEFAULT_INSTANCE;

    protected DumbService() {
    }

    public static DumbService getInstance(Project project) {
        if (DEFAULT_INSTANCE == null) {
            synchronized (DumbService.class) {
                if (DEFAULT_INSTANCE == null) {
                    DEFAULT_INSTANCE = new DefaultDumbService();
                }
            }
        }
        return DEFAULT_INSTANCE;
    }

    public static boolean isDumb(Project project) {
        return false;
    }

    public abstract void runWhenSmart(Runnable runnable);

    public static class DefaultDumbService extends DumbService {
        @Override
        public void runWhenSmart(Runnable runnable) {
            runnable.run();
        }
    }
}
