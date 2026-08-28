package com.github.nadiajetbrains.plugina

import com.github.nadiajetbrains.plugina.actions.ShowErrorAction
import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.testFramework.LoggedErrorProcessor
import com.intellij.testFramework.TestActionEvent
import com.intellij.testFramework.fixtures.BasePlatformTestCase

class MyPluginTest : BasePlatformTestCase() {

    fun testShowErrorActionRegistered() {
        val action = ActionManager.getInstance().getAction("com.github.nadiajetbrains.plugina.actions.ShowErrorAction")
        assertNotNull(action)
        assertEquals("Show error", action.templatePresentation.text)
    }

    fun testShowErrorActionExecution() {
        val action = ActionManager.getInstance().getAction("com.github.nadiajetbrains.plugina.actions.ShowErrorAction") as ShowErrorAction
        val event = TestActionEvent.createTestEvent(action)

        var errorLogged = false
        LoggedErrorProcessor.executeWith<Throwable>(object : LoggedErrorProcessor() {
            override fun processError(category: String, message: String, details: Array<out String>, t: Throwable?): Set<Action> {
                errorLogged = true
                return Action.NONE
            }
        }) {
            action.actionPerformed(event)
        }

        assertTrue("Expected error to be logged", errorLogged)
    }
}
