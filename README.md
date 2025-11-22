# 贪吃蛇游戏 🐍

一个用 Java Swing 实现的经典贪吃蛇游戏。

## 项目介绍

这就是vibe coding。
·这是一个完整的贪吃蛇游戏实现，使用 Java 语言开发，采用 Swing 框架进行图形界面开发。游戏具有完整的游戏逻辑、碰撞检测、分数系统等功能。

## 功能特性

- ✨ **完整的游戏逻辑**：蛇的移动、食物系统、得分机制
- 🎮 **流畅的游戏体验**：每秒 8 帧的游戏速度
- 🎨 **彩色界面**：
  - 黄色方块表示蛇头
  - 绿色方块表示蛇身
  - 红色方块表示食物
- 📊 **实时分数显示**：吃到食物加 10 分
- ⚠️ **碰撞检测**：
  - 撞墙游戏结束
  - 自己咬自己游戏结束
- 🔄 **游戏重启**：按空格键快速重新开始·

## 文件说明

| 文件名 | 说明 |
|--------|------|
| `SnakeGame.java` | 游戏主程序，包含所有游戏逻辑 |
| `README.md` | 项目说明文档 |

## 系统要求

- Java 8 或更高版本
- 支持的操作系统：Windows、macOS、Linux

## 编译和运行

### 方式一：使用命令行

```bash
# 进入项目目录
cd /Users/alien/Hello

# 编译
javac SnakeGame.java

# 运行
java SnakeGame
```

### 方式二：使用 IDE（如 IntelliJ IDEA）

1. 打开 IDE
2. 创建新项目并导入 `SnakeGame.java`
3. 编译并运行

## 游戏操作说明

| 操作 | 功能 |
|------|------|
| **↑** | 蛇向上移动 |
| **↓** | 蛇向下移动 |
| **←** | 蛇向左移动 |
| **→** | 蛇向右移动 |
| **空格** | 游戏结束后重新开始 |

## 游戏规则

1. **目标**：控制蛇吃掉红色食物，得分尽可能多
2. **移动**：使用方向键控制蛇的移动方向
3. **成长**：每吃到一个食物，蛇身增长一格，得分 +10
4. **游戏结束**：
   - 蛇撞到游戏边界
   - 蛇自己咬到自己
5. **重新开始**：游戏结束后按空格键重新开始

## 代码结构

### 主要类

#### `SnakeGame` - 游戏主窗口
```java
public class SnakeGame extends JFrame
```
- 继承自 `JFrame`
- 创建游戏窗口
- 添加游戏面板

#### `GamePanel` - 游戏面板
```java
class GamePanel extends JPanel implements ActionListener, KeyListener
```
- 继承自 `JPanel`
- 实现 `ActionListener` 处理游戏更新
- 实现 `KeyListener` 处理键盘输入
- 包含所有游戏逻辑和绘制代码

### 方向枚举

```java
enum Direction {
    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);
    
    final int dx;
    final int dy;
}
```

### 主要方法

| 方法名 | 说明 |
|--------|------|
| `resetGame()` | 重置游戏状态 |
| `generateFood()` | 随机生成食物位置 |
| `isPointInSnake(Point p)` | 检查点是否在蛇身体内 |
| `updateGame()` | 更新游戏逻辑 |
| `paintComponent(Graphics g)` | 绘制游戏画面 |
| `actionPerformed(ActionEvent e)` | 处理游戏更新事件 |
| `keyPressed(KeyEvent e)` | 处理键盘按下事件 |

## 游戏常量配置

在 `GamePanel` 类中定义的常量可以调整游戏参数：

```java
private static final int WINDOW_WIDTH = 800;      // 窗口宽度
private static final int WINDOW_HEIGHT = 600;     // 窗口高度
private static final int GRID_SIZE = 20;          // 网格大小
private static final int GAME_SPEED = 8;          // 游戏速度（FPS）
```

**调整建议**：
- 提高 `GAME_SPEED` 值使游戏更快（如改为 10）
- 降低 `GAME_SPEED` 值使游戏更慢（如改为 6）

## 技术细节

### 使用的 Java 技术

- **Swing GUI**：用于创建图形界面
- **LinkedList**：存储蛇的身体段
- **Timer**：控制游戏帧率和逻辑更新
- **Graphics2D**：高级绘制功能
- **KeyListener**：键盘输入监听
- **ActionListener**：事件监听

### 核心算法

1. **蛇的移动**：每帧在蛇头前面添加新段，同时移除蛇尾（除非吃到食物）
2. **碰撞检测**：检查蛇头是否超出边界或与蛇身重叠
3. **食物生成**：随机生成坐标直到找到不在蛇身上的位置
4. **分数系统**：吃到食物时增加 10 分

## 常见问题

### Q: 编译时出现 Timer 类歧义错误？
**A**: 使用完全限定名 `javax.swing.Timer` 而不是 `Timer`，因为 `java.util` 和 `javax.swing` 中都有 Timer 类。

### Q: 如何加快或减慢游戏速度？
**A**: 修改 `GAME_SPEED` 常量值。值越大游戏越快，值越小游戏越慢。

### Q: 游戏窗口无法关闭？
**A**: 点击窗口右上角的关闭按钮，或按 Ctrl+C（macOS 为 Cmd+C）在终端中停止程序。

### Q: 如何修改游戏窗口大小？
**A**: 修改 `WINDOW_WIDTH` 和 `WINDOW_HEIGHT` 常量值。

## 扩展功能建议

- 🎵 添加游戏音效和背景音乐
- 🏆 添加排行榜和高分记录
- 🎯 添加难度等级选择
- 🎨 添加主题切换功能
- 🕐 添加计时器显示游戏时间
- 🍔 添加多种食物类型
- 💫 添加特殊道具和加成
- 🌙 添加暗黑模式

## 许可证

这个项目可自由使用和修改。

## 作者

Created by ALIEN6657

## 更新日志

### v1.0 (2025年11月22日)
- 初始版本发布
- 完整的游戏基础功能
- 支持编译和运行

## 联系方式

如有问题或建议，欢迎反馈！

---

**祝你游戏愉快！** 🎮✨
