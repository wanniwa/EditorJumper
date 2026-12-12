package com.github.wanniwa.editorjumper.editors

import java.io.File

enum class LaunchMode { WORKBUDDY, ANTIGRAVITY }

// Both WorkBuddy editions accept a local folder or one of these document types.
private val workBuddyDocuments = setOf(
    "doc", "dot", "wps", "wpt", "docx", "dotx", "docm", "dotm",
    "xls", "xlt", "xlsx", "xltx", "xlsm", "xltm", "csv",
    "ppt", "pptx", "pptm", "potx", "potm", "pot", "pdf", "md", "html", "txt",
    "jpg", "jpeg", "png", "webp", "wav", "aac", "mp3", "m4a", "xmind"
)

internal fun workBuddyTarget(projectPath: String, filePath: String?): String =
    filePath?.takeIf { File(it).extension.lowercase() in workBuddyDocuments } ?: projectPath

internal fun isLegacyAntigravity(executable: String): Boolean {
    val dir = File(executable).parentFile ?: return false
    return File(dir, "resources/app/product.json").isFile ||
        File(dir, "../Resources/app/product.json").isFile || File(dir, "../product.json").isFile
}
