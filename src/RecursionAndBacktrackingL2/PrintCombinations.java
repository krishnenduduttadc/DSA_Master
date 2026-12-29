package RecursionAndBacktrackingL2;

public class PrintCombinations {
    public static void main(String[] args) {
        combination(1, 4, 2, "");
    }

    private static void combination(int box, int totalBoxes, int left, String asf) {
        if (left > totalBoxes - box + 1) return;   // not enough boxes left

        if (box > totalBoxes) {
            System.out.println(asf);
            return;
        }

        if (left > 0) {
            combination(box + 1, totalBoxes, left - 1, asf + "i");   // place item
        }
        combination(box + 1, totalBoxes, left, asf + "-");           // leave empty
    }
}