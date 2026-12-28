package arrays;

import java.util.HashMap;
import java.util.HashSet;

public class findCommonElementsFrom_N_arryas {
    static void main() {

   /*   Time: O(N × M) expected
        N = Number of arrays
        M = Maximum number of elements in an array
        Space: O(M)
    */

        int[][] arr = {
                {1, 2, 3, 4, 5, 6, 7},
                {1, 2, 4, 8, 7},
                {1, 4, 7, 9},
                {4, 7, 1, 10}
        };


        HashSet<Integer> commonset = new HashSet<>();

        //ADD first array elements
        for (int num : arr[0]) {
            commonset.add(num);
        }

        //check remaining arrays
        for (int i = 1; i < arr.length; i++) {

            HashSet<Integer> current = new HashSet<>();
            for (int n : arr[i]) {
                if (commonset.contains(n)) {
                    current.add(n);

                }
            }
            /* common = elements that survived previous comparisons.
            current = elements that survived the latest comparison.
            We replace the old set with the new set.
            So, after every iteration, common contains elements that are present in every array processed so far.
          */
            commonset = current;

        }
//        System.out.println(commonset);

        System.out.println();
        System.out.println("------------------Using hashmap----------------------");
        System.out.println("Instead of repeatedly creating new HashSets, count how many arrays contain each element.");
//        o(m*n)
//        HashMap → Tracks how many arrays contain each element.
//        HashSet seen → Prevents duplicate counting within one array.


        HashMap<Integer, Integer> map = new HashMap<>();

        for (int[] a : arr) {

            HashSet<Integer> seen = new HashSet<>();
            for (int num : a) {
                if (seen.add(num)) {
                    map.put(num, map.getOrDefault(num, 0) + 1);
                }
            }

        }
           /* for (int key : map.keySet()) {
                if (map.get(key) == arr.length) {
                    System.out.print(key + " ");
                }
            }*/


        System.out.println();
        System.out.println("------------------ Sorting + Two Pointers ----------------------");
        System.out.println("This is ok for 2 arrays, time complexity is o( m + n ) but for n no of arrays time complexity goes to \t\n" +
                "O(N × M log M) ");

        int[] a = {1, 2, 3, 4, 5};
        int[] b = {1, 2, 4, 7, 8};

        int i = 0, j = 0;

        while (i < a.length && j < b.length) {

            if (a[i] == b[j]) {
                System.out.println(a[i]);
                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }

    }

}


