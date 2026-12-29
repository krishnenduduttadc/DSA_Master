package RecursionAndBacktrackingL2;

public class Permutation2 {
    public static void main(String[] args) {
        permutations(1, 3, new boolean[2], 0, "");
    }

    public static void permutations(int box, int nboxes, boolean[] used,
                                    int placed, String asf) {
        if (box > nboxes) {
            if (placed == used.length) System.out.println(asf);
            return;
        }

        // option 1: this box takes an unused item
        for (int i = 0; i < used.length; i++) {
            if (used[i]) continue;

            used[i] = true;
            permutations(box + 1, nboxes, used, placed + 1, asf + (i + 1));
            used[i] = false;
        }

        // option 2: this box stays empty
        permutations(box + 1, nboxes, used, placed, asf + "0");
    }
}