package arrays;

import java.util.*;

public class Merge2_Sorted_Arrays {
    static class Node {
        int value;
        int arrayIndex;
        int elementIndex;

        public Node(int value, int arrayIndex, int elementIndex) {
            this.value = value;
            this.arrayIndex = arrayIndex;
            this.elementIndex = elementIndex;
        }

    }

    static void main() {

        int a[] = {1, 3, 5, 8};
        int b[] = {2, 4, 6, 12, 15};
//        int[] ints = mergeAndSortedArrya(a, b);
        List<Integer> integers = mergeKSortedArrays_OptimizedApproach();
//        List<Integer> integers = mergeKSortedArrays_SimpleApproach();
        System.out.println(integers);

//        System.out.println(Arrays.toString(ints));
    }

    //       Time Complexity: O(n + m)
    //       Space Complexity: O(n + m)
    static int[] mergeAndSortedArrya(int[] a, int[] b) {
        int mergerArryas[] = new int[a.length + b.length];

        int i = 0, j = 0, k = 0;

        //merge 2 arryas
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                mergerArryas[k] = a[i];
                k++;
                i++;
            } else {
                mergerArryas[k] = b[j];
                k++;
                j++;
            }
        }
        while (i < a.length) {
            mergerArryas[k] = a[i];
            k++;
            i++;
        }
        while (j < b.length) {
            mergerArryas[k] = b[j];
            k++;
            j++;
        }
        return mergerArryas;

    }


    //: O(N log N) Space: O(N)
    static List<Integer> mergeKSortedArrays_SimpleApproach() {

        int[][] arr = {
                {1, 4, 7},
                {2, 5, 8},
                {3, 6, 9}
        };
        // Create a magic box
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Put all numbers inside the magic box
        for (int[] a : arr) {
            for (int num : a) {
                pq.add(num);
            }
        }

        // Create an empty list
        List<Integer> result = new ArrayList<>();

        // Take out the smallest number one by one
        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }
        return result;

    }





    //    Time: O(N log K)   O(N) including result, or O(K) auxiliary heap space
    static List<Integer> mergeKSortedArrays_OptimizedApproach() {

        int[][] arr = {
                {1, 4, 7},
                {2, 5, 8},
                {3, 6, 9}
        };

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.value, b.value));

        //Add first element of every array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length > 0) {
                pq.add(new Node(arr[i][0], i, 0));
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        while (!pq.isEmpty()) {

            Node curr = pq.poll();
            result.add(curr.value);

            int nextIndex = curr.elementIndex + 1;
            int arrayIndex = curr.arrayIndex;

            //Add next element from the same arrya
            if (nextIndex < arr[arrayIndex].length) {
                pq.add(new Node(arr[arrayIndex][nextIndex], arrayIndex, nextIndex));
            }


        }

//        System.out.println(result);

        return result;
    }


}
