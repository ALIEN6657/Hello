import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SnakeGame extends JFrame {
    public SnakeGame() {
        setTitle("贪吃蛇游戏");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(new GamePanel());
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SnakeGame());
    }
}

class GamePanel extends JPanel implements ActionListener, KeyListener {
    // 游戏常量
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final int GRID_SIZE = 20;
    private static final int GRID_WIDTH = WINDOW_WIDTH / GRID_SIZE;
    private static final int GRID_HEIGHT = WINDOW_HEIGHT / GRID_SIZE;
    private static final int GAME_SPEED = 8;

    // 颜色定义
    private static final Color COLOR_BLACK = new Color(0, 0, 0);
    private static final Color COLOR_WHITE = new Color(255, 255, 255);
    private static final Color COLOR_RED = new Color(255, 0, 0);
    private static final Color COLOR_GREEN = new Color(0, 255, 0);
    private static final Color COLOR_YELLOW = new Color(255, 255, 0);

    // 方向枚举
    enum Direction {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        final int dx;
        final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }
    }

    // 游戏状态
    private LinkedList<Point> snake;
    private Direction direction;
    private Direction nextDirection;
    private Point food;
    private int score;
    private boolean gameOver;
    private javax.swing.Timer gameTimer;

    public GamePanel() {
        setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        setBackground(COLOR_BLACK);
        setFocusable(true);
        addKeyListener(this);

        resetGame();

        gameTimer = new javax.swing.Timer((int) (1000.0 / GAME_SPEED), this);
        gameTimer.start();
    }

    /**
     * 重置游戏状态
     */
    private void resetGame() {
        snake = new LinkedList<>();
        int startX = GRID_WIDTH / 2;
        int startY = GRID_HEIGHT / 2;

        snake.add(new Point(startX, startY));
        snake.add(new Point(startX - 1, startY));
        snake.add(new Point(startX - 2, startY));

        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;

        generateFood();
        score = 0;
        gameOver = false;
    }

    /**
     * 生成食物位置
     */
    private void generateFood() {
        Random rand = new Random();
        Point newFood;
        do {
            newFood = new Point(rand.nextInt(GRID_WIDTH), rand.nextInt(GRID_HEIGHT));
        } while (snake.contains(newFood));

        food = newFood;
    }

    /**
     * 检查点是否在蛇身体内
     */
    private boolean isPointInSnake(Point p) {
        for (Point segment : snake) {
            if (segment.equals(p)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 更新游戏逻辑
     */
    private void updateGame() {
        if (gameOver) {
            return;
        }

        direction = nextDirection;

        // 计算蛇头新位置
        Point head = snake.getFirst();
        Point newHead = new Point(head.x + direction.dx, head.y + direction.dy);

        // 检查撞墙
        if (newHead.x < 0 || newHead.x >= GRID_WIDTH ||
                newHead.y < 0 || newHead.y >= GRID_HEIGHT) {
            gameOver = true;
            return;
        }

        // 检查自己咬自己
        if (isPointInSnake(newHead)) {
            gameOver = true;
            return;
        }

        // 移动蛇
        snake.addFirst(newHead);

        // 检查是否吃到食物
        if (newHead.equals(food)) {
            score += 10;
            generateFood();
        } else {
            snake.removeLast();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 绘制蛇
        for (int i = 0; i < snake.size(); i++) {
            Point segment = snake.get(i);
            int x = segment.x * GRID_SIZE;
            int y = segment.y * GRID_SIZE;

            if (i == 0) {
                // 蛇头为黄色
                g2d.setColor(COLOR_YELLOW);
            } else {
                // 蛇身为绿色
                g2d.setColor(COLOR_GREEN);
            }
            g2d.fillRect(x + 1, y + 1, GRID_SIZE - 2, GRID_SIZE - 2);
        }

        // 绘制食物（红色）
        g2d.setColor(COLOR_RED);
        g2d.fillRect(food.x * GRID_SIZE + 1, food.y * GRID_SIZE + 1,
                GRID_SIZE - 2, GRID_SIZE - 2);

        // 绘制分数
        g2d.setColor(COLOR_WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 10, 30);

        // 如果游戏结束，显示结束信息
        if (gameOver) {
            g2d.setColor(COLOR_RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 36));
            String gameOverText = "Game Over!";
            FontMetrics fm = g2d.getFontMetrics();
            int textX = (WINDOW_WIDTH - fm.stringWidth(gameOverText)) / 2;
            g2d.drawString(gameOverText, textX, WINDOW_HEIGHT / 2 - 20);

            g2d.setFont(new Font("Arial", Font.BOLD, 20));
            g2d.setColor(COLOR_WHITE);
            String restartText = "Press SPACE to restart";
            textX = (WINDOW_WIDTH - fm.stringWidth(restartText)) / 2;
            g2d.drawString(restartText, textX, WINDOW_HEIGHT / 2 + 30);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (keyCode == KeyEvent.VK_UP && direction != Direction.DOWN) {
            nextDirection = Direction.UP;
        } else if (keyCode == KeyEvent.VK_DOWN && direction != Direction.UP) {
            nextDirection = Direction.DOWN;
        } else if (keyCode == KeyEvent.VK_LEFT && direction != Direction.RIGHT) {
            nextDirection = Direction.LEFT;
        } else if (keyCode == KeyEvent.VK_RIGHT && direction != Direction.LEFT) {
            nextDirection = Direction.RIGHT;
        } else if (keyCode == KeyEvent.VK_SPACE && gameOver) {
            resetGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
