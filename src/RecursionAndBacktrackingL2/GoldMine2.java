package RecursionAndBacktrackingL2;

public class GoldMine2 {
    static int travel(int[][] arr, int i, int j, boolean[][] visited) {
        if (i < 0 || j < 0 || i >= arr.length || j >= arr[0].length
                || arr[i][j] == 0 || visited[i][j]) {
            return 0;
        }
        visited[i][j] = true;

        return arr[i][j]
                + travel(arr, i - 1, j, visited)
                + travel(arr, i + 1, j, visited)
                + travel(arr, i, j - 1, visited)
                + travel(arr, i, j + 1, visited);
    }

    public static int getMaxGold(int[][] arr) {
        boolean[][] visited = new boolean[arr.length][arr[0].length];
        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                // returns 0 for empty or visited cells
                max = Math.max(max, travel(arr, i, j, visited));
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] arr = {
                {0, 1, 4, 2, 8, 2},
                {4, 3, 6, 5, 0, 4},
                {1, 2, 4, 1, 4, 6},
                {2, 0, 7, 3, 2, 2},
                {3, 1, 5, 9, 2, 4},
                {2, 7, 0, 8, 5, 1}
        };
        System.out.println(getMaxGold(arr));   // 120
    }
}