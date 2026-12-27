package GraphL3;

import java.util.*;

public class NumberOfDistinctIslands {

    static int numDistinctIslands(char[][] grid) {
        Set<String> shapes = new HashSet<>();

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    StringBuilder shape = new StringBuilder();
                    dfs(grid, r, c, r, c, shape);
                    shapes.add(shape.toString()); // duplicates are ignored
                }
            }
        }
        return shapes.size();
    }

    // (r0, c0) is the first cell found in this island
    static void dfs(char[][] grid, int r, int c, int r0, int c0, StringBuilder shape) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                || grid[r][c] != '1') return;

        grid[r][c] = '0'; // mark visited
        shape.append(r - r0).append(',').append(c - c0).append(';'); // relative position

        dfs(grid, r - 1, c, r0, c0, shape);
        dfs(grid, r + 1, c, r0, c0, shape);
        dfs(grid, r, c - 1, r0, c0, shape);
        dfs(grid, r, c + 1, r0, c0, shape);
    }

    public static void main(String[] args) {
        char[][] grid = {
                {'1', '1', '0', '0', '1'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };

        System.out.println("Number of distinct islands: " + numDistinctIslands(grid)); // 3
    }
}