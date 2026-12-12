# Editor Jumper

<div align="center">
  <img src="src/main/resources/META-INF/pluginIcon.svg" alt="Editor Jumper Icon" width="128" height="128"/>
</div>

<div >
  <img src="https://img.shields.io/badge/JetBrains-Plugin-orange" alt="JetBrains Plugin"/>
  <img src="https://img.shields.io/badge/License-MIT-blue" alt="License"/>
  <a href="README_CN.md"><img src="https://img.shields.io/badge/文档-中文版-red.svg" alt="Chinese Doc"/></a>
</div>

## 🔍 Introduction

Use independent shortcuts in IntelliJ IDEA and other JetBrains IDEs to open the same project and caret in another editor.

## Direct shortcuts

| Shortcut | Destination |
| --- | --- |
| Alt+Shift+2 | Zhanlu Editor |
| Alt+Shift+3 | Visual Studio Code |
| Alt+Shift+4 | Cursor |
| Alt+Shift+5 | Trae |
| Ctrl+Alt+6 | Antigravity IDE |
| Ctrl+Alt+7 | Antigravity desktop app |
| Ctrl+Alt+8 | WorkBuddy (China) |
| Ctrl+Alt+9 | WorkBuddy AI (International) |

Antigravity IDE supports file and caret navigation in both directions. The standalone Antigravity app opens or comes to the foreground. Both WorkBuddy editions open supported documents such as Markdown, TXT, PDF and Office files, or the project folder for source code. These three desktop apps are destinations only and do not need the VSIX.

Alt+Shift+O/P keep using the selected editor. A direct jump leaves both the global and per-project defaults unchanged. Use Tools → EditorJumper for the full list. Search Settings → Keymap for EditorJumper to change bindings or add shortcuts for Trae CN, Windsurf and other editors.

Install EditorJumper-V in the other editors and press Alt+Shift+1 to return to IDEA. The same VSIX also supports direct jumps between VS Code-compatible editors. Use Option on macOS.

<div align="center">
  <img src="image/JumpAndBack.gif" alt="Jump and Back Demo" width="800"/>
</div>
<div align="center">
  <img src="image/ConfigurationPanel.png" alt="Configuration Panel" width="600"/>
</div>
## 🌟 Features

- 🚀 **Seamless Editor Switching**
  - Quickly jump between JetBrains IDE and Zhanlu, VS Code, Cursor, Trae, Windsurf, Void, Kiro, Qoder, JoyCode
  - Automatically positions to the same cursor location (line and column)
  - Perfectly maintains editing context without interrupting workflow
  - Workspace file support - all editors now support workspace files (.code-workspace) for multi-root projects


- ⚡ **Multiple Trigger Methods**
  - Right-click in editor - select "Open in [Editor Name]" (name updates based on selected editor)
  - Tools menu - select "Open in [Editor Name]" (name updates based on selected editor)
  - Standard mode jump- Alt+Shift+O / Option+Shift+O ()
  - Ultra-fast jump（mac）- Alt+Shift+P / Option+Shift+P

- 🎚️ **Easy Target Editor Selection**
  - Status bar widget - click the editor icon to select which editor to jump to


## 💻 System Requirements

- Works with any JetBrains IDE (IntelliJ IDEA, WebStorm, PyCharm, etc.)
- Requires IDE version 2023 or newer

## 📥 Local installation

1. In IDEA, use Settings → Plugins → Gear → Install Plugin from Disk, select EditorJumper-2.3.0.zip and restart.
2. In each VS Code-compatible editor you jump from, use Extensions → … → Install from VSIX and choose the same editorjumper-1.4.0.vsix.

## ⚙️ Configuration

Windows checks common installation directories and PATH, including C:\Program Files\Zhanlu\Zhanlu.exe and user or system installations of VS Code. To override detection, enter an executable in Settings → Tools → EditorJumper.

Direct jumps honor the project's saved .code-workspace setting and open the project alone if no file is active. Save edits before switching to see them in the other application.

## 🚀 Usage

### Via Keyboard Shortcut

| Usage Scenario | Alt+Shift+O / Option+Shift+O | Alt+Shift+P / Option+Shift+P          |
|-----------------|------------------------------|---------------------------------------|
| **On Project Folder** | Ultra-fast project opening | Ultra-fast project opening |
| **On Specific File** | Automatically opens project + file | Faster on Mac (requires project opened first, otherwise opens single file), no difference on Windows |

**Recommendations:**
- **Mac users**: Use Option+Shift+O, experienced users can use Option+Shift+P for faster experience

### Via Context Menu

1. Right-click in the editor
2. Select "Open in External Editor"

### Via Tools Menu

1. Click on Tools in the top menu bar
2. Select "Open in External Editor"

### Switch Target via Status Bar

1. Click on the jump icon in the IDE's bottom status bar
2. Select the editor you want to jump to from the dropdown menu
   ![Select Target Editor](image/SelectTargetEditor.png)
3. Use any of the trigger methods above (keyboard shortcut, right-click, or Tools menu) to perform the jump

## 🔄 Complementary Use

> Recommended to use with [EditorJumper-V](https://github.com/wanniwa/EditorJumper-V) to quickly return to JetBrains IDE from Cursor, VS Code, Trae, Windsurf, Void, Kiro, Qoder, JoyCode

## 🤝 Contribution

Pull Requests and Issues are welcome to help improve this plugin!

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details

## Star History

[![Star History Chart](https://api.star-history.com/svg?repos=wanniwa/EditorJumper&type=Date)](https://www.star-history.com/#wanniwa/EditorJumper&Date)
