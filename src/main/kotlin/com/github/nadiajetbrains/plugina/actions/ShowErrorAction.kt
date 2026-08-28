package com.github.nadiajetbrains.plugina.actions

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.diagnostic.thisLogger

class ShowErrorAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        thisLogger().error("Show error action executed: invalid code called", RuntimeException("Invalid code called"))
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
}
