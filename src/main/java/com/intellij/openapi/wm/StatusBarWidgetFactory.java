package com.intellij.openapi.wm;

import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NotNull;

public interface StatusBarWidgetFactory {
    @NotNull
    String getId();

    @Nls(capitalization = Nls.Capitalization.Title)
    String getDisplayName();

    @NotNull
    StatusBarWidget createWidget(@NotNull Project project);

    boolean isAvailable(@NotNull Project project);

    void disposeWidget(@NotNull StatusBarWidget widget);

    boolean canBeEnabledOn(@NotNull StatusBar statusBar);

    boolean isEnabledByDefault();

    boolean isConfigurable();
}
