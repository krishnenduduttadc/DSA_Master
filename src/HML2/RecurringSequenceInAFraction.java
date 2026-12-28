package HML2;

import java.util.HashMap;

public class RecurringSequenceInAFraction {
    public static String solution(int num, int den) {
        StringBuilder ans = new StringBuilder();
        if (num != 0 && (num < 0) != (den < 0)) ans.append('-');

        long n = Math.abs((long) num);   // cast before abs
        long d = Math.abs((long) den);

        ans.append(n / d);
        long r = n % d;
        if (r == 0) return ans.toString();
        ans.append('.');

        HashMap<Long, Integer> seen = new HashMap<>();   // remainder -> position
        while (r != 0) {
            int pos = seen.getOrDefault(r, -1);
            if (pos != -1) {                             // digits repeat from pos
                ans.insert(pos, '(').append(')');
                break;
            }
            seen.put(r, ans.length());

            r *= 10;
            ans.append(r / d);
            r %= d;
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        System.out.println(solution(8, 4));    // 2
        System.out.println(solution(1, 6));    // 0.1(6)
        System.out.println(solution(-1, 2));   // -0.5
    }
}