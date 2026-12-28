package HML2;

import java.util.HashSet;

public class LineReflection {
    public static boolean isReflected(int[][] points) {
        HashSet<String> set = new HashSet<>();
        long min = Integer.MAX_VALUE;
        long max = Integer.MIN_VALUE;

        for (int[] p : points) {
            min = Math.min(min, p[0]);
            max = Math.max(max, p[0]);
            set.add(p[0] + "," + p[1]);
        }

        long sum = min + max;   // x + mirrored x

        for (int[] p : points) {
            if (!set.contains((sum - p[0]) + "," + p[1])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] points = {{1, 1}, {9, 1}, {8, 2}, {2, 2}};
        System.out.println(isReflected(points));   // true
    }
}