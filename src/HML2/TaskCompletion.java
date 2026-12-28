package HML2;

public class TaskCompletion {
    public static void main(String[] args) {
        int[] completed = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        complete(156, completed);
    }

    static void complete(int n, int[] completed) {
        boolean[] done = new boolean[n + 1];
        for (int task : completed) done[task] = true;   // assumes 1..n

        StringBuilder one = new StringBuilder();
        StringBuilder two = new StringBuilder();
        boolean first = true;

        for (int i = 1; i <= n; i++) {
            if (done[i]) continue;
            (first ? one : two).append(i).append(' ');
            first = !first;
        }

        System.out.println(one);
        System.out.println(two);
    }
}