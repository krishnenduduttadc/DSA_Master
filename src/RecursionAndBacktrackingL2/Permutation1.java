package RecursionAndBacktrackingL2;

public class Permutation1 {
    public static void permutations(int[] boxes, int item, int totalItems) {
        if (item > totalItems) {
            for (int box : boxes) System.out.print(box);
            System.out.println();
            return;
        }

        for (int i = 0; i < boxes.length; i++) {
            if (boxes[i] != 0) continue;       // box is taken
            boxes[i] = item;                   // choose
            permutations(boxes, item + 1, totalItems);
            boxes[i] = 0;                      // un-choose
        }
    }

    public static void main(String[] args) {
        permutations(new int[5], 1, 3);
    }
}