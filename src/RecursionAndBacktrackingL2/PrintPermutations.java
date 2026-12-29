package RecursionAndBacktrackingL2;

public class PrintPermutations {
    public static void main(String[] args) {
        permute(new int[3], 1, 2);
    }

    private static void permute(int[] boxes, int item, int totalItems) {
        if (item > totalItems) {
            for (int box : boxes) System.out.print(box);
            System.out.println();
            return;
        }

        for (int i = 0; i < boxes.length; i++) {
            if (boxes[i] != 0) continue;    // taken

            boxes[i] = item;                // choose
            permute(boxes, item + 1, totalItems);
            boxes[i] = 0;                   // un-choose
        }
    }
}