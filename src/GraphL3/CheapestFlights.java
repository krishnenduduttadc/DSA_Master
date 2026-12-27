package GraphL3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

import java.util.*;

public class CheapestFlights {

    // flights are {from, to, price}
    static int findCheapestFlight(int n, int[][] flights, int src, int dst, int k) {
        int INF = Integer.MAX_VALUE;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        // pass i finds the cheapest routes using at most i flights
        for (int i = 0; i <= k; i++) {
            int[] next = dist.clone();
            for (int[] f : flights) {
                if (dist[f[0]] != INF) {
                    next[f[1]] = Math.min(next[f[1]], dist[f[0]] + f[2]);
                }
            }
            dist = next;
        }
        return dist[dst] == INF ? -1 : dist[dst];
    }

    public static void main(String[] args) {
        int[][] flights = {
                {0, 1, 100}, {1, 2, 100}, {2, 0, 100},
                {1, 3, 600}, {2, 3, 200}
        };
        System.out.println(findCheapestFlight(4, flights, 0, 3, 1)); // 700
    }
}