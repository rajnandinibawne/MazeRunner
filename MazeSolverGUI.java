import javax.swing.*;
import java.awt.*;
import java.util.*;

public class MazeSolverGUI extends JPanel {
    static final int CELL = 40;
    static final int ROWS = 5, COLS = 7;
    static char[][] maze = {
        { 'S', '.', '.', '#', '.', '.', '.' },
        { '.', '#', '.', '.', '.', '#', '.' },
        { '.', '#', '.', '#', '.', '.', '.' },
        { '.', '.', '#', '.', '#', '.', '.' },
        { '#', '.', '#', 'E', '.', '#', '.' }
    };

    static boolean[][] visited = new boolean[ROWS][COLS];
    static java.util.List<int[]> path = new ArrayList<>();
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) {
        JFrame frame = new JFrame("Maze Solver - DFS");
        MazeSolverGUI panel = new MazeSolverGUI();
        frame.add(panel);
        frame.setSize(COLS * CELL + 20, ROWS * CELL + 40);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        int[] start = findStart();
        dfs(start[0], start[1]);
        panel.repaint(); // Show solution
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++) {
                switch (maze[i][j]) {
                    case '#': g.setColor(Color.BLACK); break;
                    case 'S': g.setColor(Color.GREEN); break;
                    case 'E': g.setColor(Color.RED); break;
                    default: g.setColor(Color.WHITE);
                }
                g.fillRect(j * CELL, i * CELL, CELL, CELL);
                g.setColor(Color.GRAY);
                g.drawRect(j * CELL, i * CELL, CELL, CELL);
            }

        // Draw path
        g.setColor(Color.BLUE);
        for (int[] p : path) {
            g.fillOval(p[1] * CELL + CELL / 3, p[0] * CELL + CELL / 3, CELL / 3, CELL / 3);
        }
    }

    static boolean dfs(int x, int y) {
        if (!isValid(x, y) || visited[x][y] || maze[x][y] == '#') return false;
        visited[x][y] = true;
        path.add(new int[]{x, y});

        if (maze[x][y] == 'E') return true;

        for (int i = 0; i < 4; i++) {
            if (dfs(x + dx[i], y + dy[i])) return true;
        }

        path.remove(path.size() - 1); // Backtrack
        return false;
    }

    static boolean isValid(int x, int y) {
        return x >= 0 && y >= 0 && x < ROWS && y < COLS;
    }

    static int[] findStart() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (maze[i][j] == 'S')
                    return new int[]{i, j};
        return null;
    }
}
