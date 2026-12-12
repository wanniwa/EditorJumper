# Editor Jumper

<div align="center">
  <img src="src/main/resources/META-INF/pluginIcon.svg" alt="Editor Jumper图标" width="128" height="128"/>
</div>

<div >
  <img src="https://img.shields.io/badge/JetBrains-Plugin-orange" alt="JetBrains Plugin"/>
  <img src="https://img.shields.io/badge/License-MIT-blue" alt="License"/>
  <a href="README.md"><img src="https://img.shields.io/badge/Doc-English-blue.svg" alt="English Doc"/></a>
</div>

## 🔍 简介

在 IDEA 等 JetBrains IDE 中，用独立快捷键将项目和当前文件打开到 Zhanlu、VS Code、Antigravity IDE、Cursor、Trae 等编辑器，并保留光标位置。

## 直接跳转

| 快捷键 | 目标 |
| --- | --- |
| Alt+Shift+2 | Zhanlu 编辑器窗口 |
| Alt+Shift+3 | VS Code |
| Alt+Shift+4 | Cursor |
| Alt+Shift+5 | Trae |
| Ctrl+Alt+6 | Antigravity IDE |
| Ctrl+Alt+7 | Antigravity 桌面应用 |
| Ctrl+Alt+8 | WorkBuddy 国内版 |
| Ctrl+Alt+9 | WorkBuddy AI 国际版 |

Antigravity IDE 支持文件行列定位和反向跳转。独立的 Antigravity 桌面应用只启动或切到前台。两款 WorkBuddy 可直接打开 Markdown、TXT、PDF、Office 等文档，遇到源码时打开项目目录。这三个桌面应用只作为跳转目标，不安装 VSIX。

直跳不会修改状态栏或项目中的默认目标。用 Alt+Shift+O/P 仍可跳到原来的默认目标。在“工具 → EditorJumper”中可直接选择其他编辑器，在“设置 → 键盘映射”搜索 EditorJumper 可给 Trae CN、Windsurf 等单独绑键。

在其他编辑器安装配套的 EditorJumper-V 后，按 Alt+Shift+1 可返回 IDEA。同一个 VSIX 也支持各 VS Code 系编辑器之间直接互跳。macOS 用 Option 代替 Alt。

<div align="center">
  <img src="image/JumpAndBack.gif" alt="Jump and Back Demo" width="800"/>
</div>
<div align="center">
  <img src="image/ConfigurationPanel.png" alt="Configuration Panel" width="600"/>
</div>
## 🌟 功能特点

- 🚀 **无缝编辑器切换**
  - 快速在 JetBrains IDE 和 Zhanlu、VS Code、Cursor、Trae、Windsurf、Void、Kiro、Qoder、JoyCode 之间跳转
  - 自动定位到相同的光标位置（行和列）
  - 完美保持编辑上下文，不中断工作流
  - 工作空间文件支持 - 所有编辑器现在都支持多根项目的工作空间文件 (.code-workspace)

- 🎯 **智能跳转行为**
  - 有文件打开时：打开相同的项目和文件，保持光标位置
  - 无文件打开时：直接在目标编辑器中打开项目
  - 兼容编辑器：支持多根项目的工作空间文件 (.code-workspace)

- ⚡ **多种触发方式**
  - 在编辑器中右击 - 选择"在 [编辑器名称] 中打开"（名称会根据选择的编辑器更新）
  - 工具菜单 - 选择"在 [编辑器名称] 中打开"（名称会根据选择的编辑器更新）
  - 快捷键 - Alt+Shift+O / Option+Shift+O
  - 极速跳转（mac）- Alt+Shift+P / Option+Shift+P

- 🎚️ **便捷的目标编辑器选择**
  - 状态栏小部件 - 点击编辑器图标选择要跳转到哪个编辑器

- 🍎 **Mac 专属功能**
  - Trae CN（国内版）勾选选项，专为中国用户提供


## 💻 系统要求

- 适用于任何 JetBrains IDE（IntelliJ IDEA、WebStorm、PyCharm 等）
- 需要 IDE 版本 2023 或更新版本

## 📥 本地安装

1. 在 IDEA 中选择“设置 → 插件 → 齿轮 → 从磁盘安装插件”，选择 EditorJumper-2.3.0.zip，重启 IDE。
2. 在每个需要发起跳转的 Zhanlu、VS Code、Antigravity IDE、Cursor 或 Trae 中，用扩展面板的“从 VSIX 安装”选择同一份 editorjumper-1.4.0.vsix。

## ⚙️ 配置

Windows 会查找常用安装目录和 PATH。Zhanlu 默认支持 C:\Program Files\Zhanlu\Zhanlu.exe，VS Code 支持用户级和系统级安装。若自动检测不到，请在“设置 → 工具 → EditorJumper”填写对应的 .exe 路径。手动填写的路径优先。

打开文件后直接按快捷键即可跳到同一行列。未打开文件时会打开项目。项目级设置中的 .code-workspace 文件也适用于直接跳转。切换前请保存要在另一款编辑器中看到的改动。

## 🚀 使用方法

### 通过快捷键

| 使用场景 | Alt+Shift+O / Option+Shift+O | Alt+Shift+P / Option+Shift+P          |
|----------|------------------------------|---------------------------------------|
| **在项目文件夹上** | 极速打开项目 | 极速打开项目                                |
| **在具体文件上** |  自动打开项目+文件 | mac更快（但需要先打开项目，否则只会打开单个文件）,windows无差别 |

**使用建议：**
- **Mac 用户**：使用 Option+Shift+O，熟悉之后想要更快速的体验用 Option+Shift+P

### 通过上下文菜单

1. 在编辑器中右击
2. 选择"在外部编辑器中打开"

### 在状态栏更换跳转目标

1. 点击 IDE 底部状态栏中的跳转图标
2. 从下拉菜单中选择要跳转到的编辑器
   ![选择目标编辑器](image/SelectTargetEditor.png)
3. 使用上述任一触发方式（快捷键、右击或工具菜单）执行跳转

## 🔄 配套使用

> 推荐与 [EditorJumper-V](https://github.com/wanniwa/EditorJumper-V) 配合使用，以便从 Cursor、VS Code、Trae、Windsurf、Void、Kiro、Qoder、JoyCode 快速返回 JetBrains IDE

## 🤝 贡献

欢迎提交 Pull Requests 和 Issues 来帮助改进这个插件！

## 📄 许可证

本项目采用 MIT 许可证 - 详情请参阅 [LICENSE](LICENSE) 文件

## 收藏历史

[![Star History Chart](https://api.star-history.com/svg?repos=wanniwa/EditorJumper&type=Date)](https://www.star-history.com/#wanniwa/EditorJumper&Date)
