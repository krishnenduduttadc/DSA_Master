package HML2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class EmployeesUnderManager {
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

    static void findCount(HashMap<String, String> map) {
        HashMap<String, List<String>> tree = new HashMap<>();
        String ceo = "";

        for (String emp : map.keySet()) {
            String man = map.get(emp);
            if (man.equals(emp)) {
                ceo = emp;
                continue;
            }
            List<String> reports = tree.getOrDefault(man, new ArrayList<>());
            reports.add(emp);
            tree.put(man, reports);
        }

        HashMap<String, Integer> result = new HashMap<>();
        count(tree, ceo, result);

        for (String emp : result.keySet()) {
            System.out.println(emp + " " + result.get(emp));
        }
    }

    // returns the number of people under man
    static int count(HashMap<String, List<String>> tree, String man,
                     HashMap<String, Integer> result) {
        int total = 0;
        for (String emp : tree.getOrDefault(man, new ArrayList<>())) {
            total += 1 + count(tree, emp, result);
        }
        result.put(man, total);
        return total;
    }
}