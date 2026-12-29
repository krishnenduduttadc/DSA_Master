package RecursionAndBacktrackingL2;

public class Abbreviation {
    public static void solution(String str, String asf, int count, int pos) {
        String pending = count > 0 ? String.valueOf(count) : "";

        if (pos == str.length()) {
            System.out.println(asf + pending);
            return;
        }

        // option 1: keep the character, writing any pending count first
        solution(str, asf + pending + str.charAt(pos), 0, pos + 1);

        // option 2: abbreviate the character
        solution(str, asf, count + 1, pos + 1);
    }

    public static void main(String[] args) {
        solution("pep", "", 0, 0);   // pep, pe1, p1p, p2, 1ep, 1e1, 2p, 3
    }
}