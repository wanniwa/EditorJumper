package com.github.wanniwa.editorjumper.actions

import com.github.wanniwa.editorjumper.utils.EditorTargetUtils
import com.github.wanniwa.editorjumper.utils.I18nUtils
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys

// Each action has its own stable Keymap entry. Only the original action follows the status bar.
class OpenInExternalEditorAction : OpenEditorAction(null)
class OpenInZhanluAction : OpenEditorAction("Zhanlu")
class OpenInVSCodeAction : OpenEditorAction("Visual Studio Code")
class OpenInCursorAction : OpenEditorAction("Cursor")
class OpenInTraeAction : OpenEditorAction("Trae")
class OpenInTraeCNAction : OpenEditorAction("Trae CN")
class OpenInWindsurfAction : OpenEditorAction("Windsurf")
class OpenInVoidAction : OpenEditorAction("Void")
class OpenInKiroAction : OpenEditorAction("Kiro")
class OpenInQoderAction : OpenEditorAction("Qoder")
class OpenInCatPawAIAction : OpenEditorAction("CatPawAI")
class OpenInAntigravityIDEAction : OpenEditorAction("Antigravity IDE")
class OpenInAntigravityAction : OpenEditorAction("Antigravity")
class OpenInWorkBuddyCNAction : OpenEditorAction("WorkBuddy")
class OpenInWorkBuddyAIAction : OpenEditorAction("WorkBuddy AI")
class OpenInCodeBuddyAction : OpenEditorAction("CodeBuddy")
class OpenInCodeBuddyCNAction : OpenEditorAction("CodeBuddy CN")
class OpenInJoyCodeAction : OpenEditorAction("JoyCode")

abstract class OpenEditorAction(internal val target: String?) : BaseAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return

        // 获取编辑器处理器
        val handler = getEditorHandler(project, target)

        // 检查编辑器路径是否存在
        if (!checkEditorPathExists(project, handler)) {
            return
        }

        val selectedFile = e.getData(CommonDataKeys.VIRTUAL_FILE)
        val editor = e.getData(CommonDataKeys.EDITOR)

        // --goto counts characters, not visual tab stops.
        if (editor == null) {
            openInExternalEditor(project, handler, selectedFile)
        } else {
            val offset = editor.caretModel.offset
            val line = editor.document.getLineNumber(offset)
            val column = offset - editor.document.getLineStartOffset(line)
            openInExternalEditor(project, handler, selectedFile, line + 1, column + 1)
        }
    }

    override fun update(e: AnActionEvent) {
        super.update(e)

        // 更新菜单项文本
        val editorType = target ?: EditorTargetUtils.getTargetEditor(e.project)
        e.presentation.text = I18nUtils.message("action.openInExternalEditor.text", editorType)
    }
}
