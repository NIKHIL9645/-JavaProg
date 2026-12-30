package arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FindDuplicates {
    static void main() {

        List list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(70);
        list.add(30);
        list.add(100);
        list.add(1);
        list.add(2);
        list.add(1);

        Object[] number = list.toArray();
        HashMap<Object, Integer> map = new HashMap<>();

        for (Object in : number) {
            if (map.containsKey(in)) {
                map.put(in, map.get(in) + 1);
            } else {
                map.put(in, 1);
            }
        }
        for (Object object : number) {
            System.out.println(object);
        }

        //unique elements
        for (Object a : map.keySet()) {
            if (map.get(a) == 1) {
                System.out.println("unique element is : " + a);
            }
        }
        System.out.println("--------------------------");

        //Duplicate elements
        for (Object a : map.keySet()) {
            if (map.get(a) > 1) {
                System.out.println("Duplicate element is : " + a);
            }
        }
        System.out.println("--------------------------");
        System.out.println("Hashmap is");

        for (Object obj : map.entrySet()) {
            System.out.println(obj);
        }

        System.out.println("--------------------------");
        System.out.println();
        System.out.println("For String Values ");

        String str = "This session is for java and this session is used for better coding ";
        String[] words = str.split(" ");

        HashMap<Object, Integer> StringHashMap = new HashMap<>();
        for (String word : words) {
            if (StringHashMap.containsKey(word)) {
                StringHashMap.put(word, StringHashMap.get(word) + 1);
            } else {
                StringHashMap.put(word, 1);
            }
        }

        System.out.println("uniques words are : ");
        for (Object o : StringHashMap.keySet()) {
            if (StringHashMap.get(o) == 1) {
                System.out.println(o);
            }
        }

        System.out.println("Duplicates are : ");
        for (Object o : StringHashMap.keySet()) {
            if (StringHashMap.get(o) > 1) {
                System.out.println(o);
            }
        }

    }
}
