package GraphL3;

import java.util.*;

public class CourseSchedule {

    // {a, b} means take b before a
    static int[] findOrder(int n, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[] indegree = new int[n];
        for (int[] p : prerequisites) {
            adj.get(p[1]).add(p[0]);
            indegree[p[0]]++;
        }

        // start with courses that need nothing
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.add(i);
        }

        int[] order = new int[n];
        int count = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            order[count++] = node;
            for (int it : adj.get(node)) {
                if (--indegree[it] == 0) q.add(it);
            }
        }
        return count == n ? order : new int[0]; // short count = cycle
    }

    public static void main(String[] args) {
        int[][] prerequisites = {{0, 1}, {1, 2}, {2, 3}};
        System.out.println(Arrays.toString(findOrder(4, prerequisites))); // [3, 2, 1, 0]
    }
}