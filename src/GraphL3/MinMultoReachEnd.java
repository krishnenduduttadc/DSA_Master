package GraphL3;

import java.util.*;

public class MinMultoReachEnd {

    static int minimumMultiplications(int[] arr, int start, int end) {
        if (start == end) return 0; // the fix

        int mod = 100000;
        int[] dist = new int[mod];
        Arrays.fill(dist, -1); // -1 = not visited

        Queue<Integer> q = new ArrayDeque<>();
        dist[start] = 0;
        q.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();
            for (int x : arr) {
                int next = (int) ((long) node * x % mod); // long avoids overflow
                if (dist[next] != -1) continue;

                dist[next] = dist[node] + 1;
                if (next == end) return dist[next];
                q.add(next);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 7};
        System.out.println(minimumMultiplications(arr, 3, 30)); // 2
    }
}