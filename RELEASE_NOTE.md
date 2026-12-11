# Fakeplayer 0.4.3

## Highlights

- Paper and Purpur 26.4 support.
- Paginated fake-player management GUI.
- OpenInv inventory integration.

## Changes

- Added Minecraft 26.4 support for Paper and Purpur. Folia 26.4 is not supported yet; support for the listed Folia versions remains experimental.
- Added a paginated chest GUI for `/fp list`. Selecting a fake player opens its settings, with controls shown according to the viewer's permissions. The GUI also offers quick access to inventory, status, and teleport actions, and asks for confirmation before removing a fake player. Console output remains text-based.
- Fixed GUI titles, item names, and lore to render in the viewer's locale.
- When `invsee-implement` is `AUTO` and OpenInv is enabled, fake-player inventories now open through OpenInv. The built-in editor remains the fallback; `SIMPLE` remains available as an explicit setting.

<details>
<summary>中文发布说明</summary>

## 亮点

- 支持 Paper 和 Purpur 26.4。
- 新增假人分页管理界面。
- 集成 OpenInv 背包查看。

## 更新内容

- 增加 Minecraft 26.4 对 Paper 和 Purpur 的支持。暂不支持 Folia 26.4；列表中的其他 Folia 版本仍为实验性支持。
- `/fp list` 改为分页箱子 GUI。点击假人图标可打开设置页，并根据查看者权限显示可用操作。GUI 也增加了背包、状态和传送快捷入口，移除假人前需要二次确认；控制台仍显示文本列表。
- 修复 GUI 标题、物品名称和描述直接显示翻译键的问题，现在会按查看者语言渲染。
- `invsee-implement` 为 `AUTO` 且 OpenInv 已启用时，假人背包会通过 OpenInv 打开。不可用时回退到内置编辑器；也可以显式设置为 `SIMPLE`。

</details>
