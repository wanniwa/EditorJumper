package com.github.wanniwa.editorjumper

import com.github.wanniwa.editorjumper.actions.OpenEditorAction
import com.github.wanniwa.editorjumper.editors.EditorConfig
import com.github.wanniwa.editorjumper.editors.EditorRegistry
import com.github.wanniwa.editorjumper.editors.findWindowsEditor
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.w3c.dom.Element
import javax.xml.parsers.DocumentBuilderFactory

class EditorJumpTest {
    @get:Rule val temp = TemporaryFolder()

    @Test fun everyEditorHasAnIndependentActionAndTheMainKeysAreStable() {
        val xml = javaClass.classLoader.getResourceAsStream("META-INF/plugin.xml")!!
        val doc = xml.use { DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(it) }
        val groups = doc.getElementsByTagName("group")
        val direct = (0 until groups.length).map { groups.item(it) as Element }
            .single { it.getAttribute("id") == "EditorJumper.Direct" }
        val actions = direct.getElementsByTagName("action")
        val keys = mutableMapOf<String, String>()
        val names = (0 until actions.length).map { i ->
            val action = actions.item(i) as Element
            val type = Class.forName(action.getAttribute("class"))
            val name = (type.getDeclaredConstructor().newInstance() as OpenEditorAction).target!!
            val binding = action.getElementsByTagName("keyboard-shortcut").item(0) as? Element
            if (binding != null) keys[name] = binding.getAttribute("first-keystroke")
            name
        }
        assertEquals(EditorRegistry.editorNames.sorted(), names.sorted())
        assertEquals(mapOf(
            "Zhanlu" to "alt shift 2", "Visual Studio Code" to "alt shift 3",
            "Cursor" to "alt shift 4", "Trae" to "alt shift 5",
            "Antigravity IDE" to "control alt 6", "Antigravity" to "control alt 7",
            "WorkBuddy" to "control alt 8", "WorkBuddy AI" to "control alt 9"
        ), keys)
    }

    @Test fun zhanluOpensTheEditorWindowWithSeparatePathArguments() {
        val exe = "C:/Program Files/Zhanlu/Zhanlu.exe"
        val handler = EditorRegistry.find("Zhanlu")!!.create(exe, null)
        val root = "D:/中文 & demo"
        val file = "$root/file name.txt"
        val folderArgs = listOf(exe, "--zhanlu-window=editor", root)
        assertEquals(folderArgs, handler.getOpenCommand(root, null, null, null).toList())
        assertEquals(folderArgs + listOf("--goto", "$file:13:4"),
            handler.getOpenCommand(root, file, 13, 4).toList())
    }

    @Test fun eachShortcutUsesItsOwnExecutable() {
        for (name in listOf("Visual Studio Code", "Cursor", "Trae", "Trae CN", "Windsurf", "Antigravity IDE")) {
            val exe = "D:/Tools/$name.exe"
            val handler = EditorRegistry.find(name)!!.create(exe, null)
            assertEquals(listOf(exe, "root", "--goto", "file:1:1"),
                handler.getOpenCommand("root", "file", null, null).toList())
        }
    }

    @Test fun desktopAppsDoNotReceiveEditorOnlyFlags() {
        val exe = temp.root.resolve("Antigravity.exe").absolutePath
        val app = EditorRegistry.find("Antigravity")!!.create(exe, null)
        assertEquals(listOf(exe), app.getOpenCommand("root", "main.kt", 3, 2).toList())
        temp.newFolder("resources", "app")
        temp.newFile("resources/app/product.json")
        assertEquals(listOf(exe, "root", "--goto", "main.kt:3:2"),
            app.getOpenCommand("root", "main.kt", 3, 2).toList())
        for (name in listOf("WorkBuddy", "WorkBuddy AI")) {
            val path = "D:/Tools/$name.exe"
            val handler = EditorRegistry.find(name)!!.create(path, null)
            assertEquals(listOf(path, "root/read me.MD"),
                handler.getOpenCommand("root", "root/read me.MD", 3, 1).toList())
            assertEquals(listOf(path, "root"), handler.getOpenCommand("root", "root/main.kt", 3, 1).toList())
            assertEquals(listOf(path, "root"), handler.getFastOpenCommand("root", null, null, null).toList())
        }
    }

    @Test fun windowsAutoDetectionHonorsInstallRootsAndPath() {
        val root = temp.newFolder("Program Files")
        val exe = root.resolve("Zhanlu/Zhanlu.exe")
        exe.parentFile.mkdirs()
        exe.createNewFile()
        val cfg = EditorConfig(name = "Zhanlu", winPath = "Zhanlu")
        assertEquals(exe.absolutePath, findWindowsEditor(cfg, mapOf("ProgramFiles" to root.path)))
        assertEquals(exe.absolutePath, findWindowsEditor(cfg, mapOf("PATH" to exe.parent)))
        assertEquals("", findWindowsEditor(cfg, emptyMap()))
    }
}
