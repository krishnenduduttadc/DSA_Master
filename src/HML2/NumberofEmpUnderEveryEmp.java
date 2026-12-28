package HML2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class NumberofEmpUnderEveryEmp {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("A", "C");
        map.put("B", "C");
        map.put("C", "F");
        map.put("D", "E");
        map.put("E", "F");
        map.put("F", "F");
        findCount(map);
    }

    private static void findCount(HashMap<String, String> map) {
        HashMap<String, List<String>> tree = new HashMap<>();
        String ceo = "";

        for (String emp : map.keySet()) {
            String man = map.get(emp);
            if (man.equals(emp)) {
                ceo = emp;
            } else {
                List<String> reports = tree.getOrDefault(man, new ArrayList<>());
                reports.add(emp);
                tree.put(man, reports);
            }
        }
        dfs(tree, ceo);
    }

    // prints each count and returns the size of man's subtree, including man
    private static int dfs(HashMap<String, List<String>> tree, String man) {
        int size = 1;
        for (String emp : tree.getOrDefault(man, new ArrayList<>())) {
            size += dfs(tree, emp);
        }
        System.out.println(man + " " + (size - 1));
        return size;
    }
}