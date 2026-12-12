package com.github.wanniwa.editorjumper.editors

import java.io.File

/** Prefer a native launcher, including when only the editor's bin directory is on PATH. */
internal fun findWindowsEditor(cfg: EditorConfig, env: Map<String, String> = System.getenv()): String {
    val relative = cfg.winExecutable ?: "${cfg.name}/${cfg.name}.exe"
    val roots = listOfNotNull(
        env["LOCALAPPDATA"]?.let { File(it, "Programs") },
        env["ProgramFiles"]?.let(::File),
        env["ProgramFiles(x86)"]?.let(::File)
    )
    roots.map { File(it, relative) }.firstOrNull { it.isFile }?.let { return it.absolutePath }
    if (cfg.winPath.isBlank()) return ""

    val dirs = env["PATH"].orEmpty().split(File.pathSeparatorChar)
        .map { File(it.trim().removeSurrounding("\"")) }.filter { it.isAbsolute }
    for (dir in dirs) {
        val exe = File(dir, "${cfg.winPath}.exe")
        if (exe.isFile) return exe.absolutePath
        if (File(dir, "${cfg.winPath}.cmd").isFile || File(dir, "${cfg.winPath}.bat").isFile) {
            val sibling = File(dir.parentFile, File(relative).name)
            return if (sibling.isFile) sibling.absolutePath else cfg.winPath
        }
    }
    return ""
}
