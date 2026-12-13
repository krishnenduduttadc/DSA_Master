package BacktrackingClaude;

import java.util.*;

public class WordSearchII {
    static class Node {
        Node[] next = new Node[26];
        String word;                                  // set only at the end of a word
    }

    static void dfs(char[][] b, int r, int c, Node node, List<String> res) {
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length) return;
        char ch = b[r][c];
        if (ch == '#' || node.next[ch - 'a'] == null) return;   // visited, or no word has this prefix
        node = node.next[ch - 'a'];
        if (node.word != null) { res.add(node.word); node.word = null; }   // null = avoid duplicates

        b[r][c] = '#';                                // CHOOSE
        dfs(b, r + 1, c, node, res);
        dfs(b, r - 1, c, node, res);
        dfs(b, r, c + 1, node, res);
        dfs(b, r, c - 1, node, res);
        b[r][c] = ch;                                 // UN-CHOOSE
    }

    public static void main(String[] args) {
        char[][] board = {
                {'o', 'a', 'a', 'n'},
                {'e', 't', 'a', 'e'},
                {'i', 'h', 'k', 'r'},
                {'i', 'f', 'l', 'v'}
        };
        String[] words = {"oath", "pea", "eat", "rain"};

        Node root = new Node();
        for (String w : words) {
            Node cur = root;
            for (char ch : w.toCharArray()) {
                if (cur.next[ch - 'a'] == null) cur.next[ch - 'a'] = new Node();
                cur = cur.next[ch - 'a'];
            }
            cur.word = w;
        }

        List<String> res = new ArrayList<>();
        for (int i = 0; i < board.length; i++)
            for (int j = 0; j < board[0].length; j++)
                dfs(board, i, j, root, res);
        System.out.println(res);   // [oath, eat]
    }
}
