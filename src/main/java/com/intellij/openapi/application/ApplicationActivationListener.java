package com.intellij.openapi.application;

import com.intellij.openapi.wm.IdeFrame;

public interface ApplicationActivationListener {
    default void applicationActivated(IdeFrame ideFrame) {
    }

    default void applicationDeactivated(IdeFrame ideFrame) {
    }
}
