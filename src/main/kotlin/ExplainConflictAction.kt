import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.ui.Messages

class ExplainConflictAction : AnAction() {

    override fun actionPerformed(event: AnActionEvent) {

        // Check current editor
        val currentEditor = event.getData(CommonDataKeys.EDITOR) ?: return

        // Contain text from current selection
        val selectedCodeText = currentEditor.selectionModel.selectedText

        // Check if anything is selected
        if (selectedCodeText.isNullOrEmpty()) {
            Messages.showInfoMessage("Firstly select git conflict in code!", "Nothing Selected")
            return
        }

        // Test: Print what is selected
        Messages.showInfoMessage("Contained selected text:\n$selectedCodeText", "Selection Test")
    }
}