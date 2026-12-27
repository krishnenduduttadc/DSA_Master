package GraphL3;

import java.util.*;

public class Kruskal {
    private List<Integer> rank;
    private List<Integer> parent;
    private List<Integer> size;

    public Kruskal(int n) {
        rank = new ArrayList<>();
        parent = new ArrayList<>();
        size = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }

    public int findUPar(int node) {
        if (node == parent.get(node)) {
            return node;
        }
        int ulp = findUPar(parent.get(node));
        parent.set(node, ulp);
        return parent.get(node);
    }

    public void unionByRank(int u, int v) {
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if (ulp_u == ulp_v) return;
        if (rank.get(ulp_u) < rank.get(ulp_v)) {
            parent.set(ulp_u, ulp_v);
        } else if (rank.get(ulp_v) < rank.get(ulp_u)) {
            parent.set(ulp_v, ulp_u);
        } else {
            parent.set(ulp_v, ulp_u);
            int rankU = rank.get(ulp_u);
            rank.set(ulp_u, rankU + 1);
        }
    }

    public void unionBySize(int u, int v) {
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if (ulp_u == ulp_v) return;
        if (size.get(ulp_u) < size.get(ulp_v)) {
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_v) + size.get(ulp_u));
        } else {
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
    }

    // edges are {u, v, weight}
    public int findMST(int[][] edges) {
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
        int mstWt = 0;

        for (int[] e : edges) {
            if (findUPar(e[0]) != findUPar(e[1])) { // no cycle
                mstWt += e[2];
                unionBySize(e[0], e[1]);
            }
        }
        return mstWt;
    }

    public static void main(String[] args) {
        int[][] edges = {{0,1,2}, {0,2,1}, {1,2,1}, {2,3,2}, {3,4,1}, {4,2,2}};
        System.out.println("MST weight: " + new Kruskal(5).findMST(edges)); // 5
    }
}
