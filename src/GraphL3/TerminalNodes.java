package GraphL3;

import java.util.*;

public class TerminalNodes {

    // Case 1: only the nodes that appear in edges {from, to}
    static Set<Integer> terminalNodes(int[][] edges) {
        Set<Integer> terminals = new TreeSet<>(); // sorted output
        for (int[] e : edges) terminals.add(e[1]);    // all destinations
        for (int[] e : edges) terminals.remove(e[0]); // drop those with outgoing edges
        return terminals;
    }

    // Case 2: nodes are 0 to n-1, including isolated ones
    static List<Integer> terminalNodes(int n, int[][] edges) {
        boolean[] hasOutgoing = new boolean[n];
        for (int[] e : edges) hasOutgoing[e[0]] = true;
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!hasOutgoing[i]) result.add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] edges = {{1, 2}, {2, 3}, {3, 4}, {4, 5}, {6, 7}};
        System.out.println(terminalNodes(edges));    // [5, 7]
        System.out.println(terminalNodes(8, edges)); // [0, 5, 7]
    }
}