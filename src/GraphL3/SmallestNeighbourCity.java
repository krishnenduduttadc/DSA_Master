package GraphL3;

import java.util.*;

public class SmallestNeighbourCity {

    // edges are {u, v, weight}, undirected
    static int findCity(int n, int[][] edges, int threshold) {
        int INF = 1_000_000_000;
        int[][] dist = new int[n][n];
        for (int[] row : dist) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) dist[i][i] = 0;

        for (int[] e : edges) {
            dist[e[0]][e[1]] = e[2];
            dist[e[1]][e[0]] = e[2];
        }

        // Floyd-Warshall: allow k as a stop between i and j
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);

        int answer = -1, best = n;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] <= threshold) count++;
            }
            if (count <= best) { // <= picks the larger city on ties
                best = count;
                answer = i;
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        int[][] edges = {{0,1,3}, {1,2,1}, {1,3,4}, {2,3,1}};
        System.out.println(findCity(4, edges, 4)); // 3
    }
}