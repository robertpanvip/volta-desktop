package com.intellij.vcsUtil

import com.intellij.openapi.ui.popup.JBPopupFactory
import java.awt.Component

fun JBPopupFactory.JBPopup.showAbove(component: Component) {
    this.show(component)
}
