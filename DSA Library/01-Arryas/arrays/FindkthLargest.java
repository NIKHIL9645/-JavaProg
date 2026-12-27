package arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class FindkthLargest {
    static void main() {


//        Time complexity: O(n²)  Space complexity: O(1)
        int arr[] = {2, 5, 6, 11, 3, 1, 13, 10};

        int k = 2;

        for (int i = 0; i < k; i++) {  //This takes O(kn) time instead of O(n²)
//        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] < arr[j]) {
                    int tmp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = tmp;
                }

            }
            /*if (i == k - 1) {
                System.out.println("K'th largest element is : " + arr[i]);
            }*/

        }
        System.out.println(arr[k - 1]);
        System.out.println(Arrays.toString(arr));


        System.out.println("-----------------Priority queue with  Time Complexity \t\n" + "O(n log k)------and space complexity is o(k)-----------------------------");
        System.out.println(" What is PriorityQueue? =>  A PriorityQueue is a special data structure in Java where elements are processed according to their priority, not their insertion order ");
        System.out.println("In Java, by default, it works as a Min Heap.\n" + "\n" + "That means the smallest element always stays at the top.");
/*
        peek()    See top element without removing
        poll()      Remove and return top element*/


//        PriorityQueue<Integer> pq = new PriorityQueue<>(); //for largest element '
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); //for smallest element '


        for (int num : arr) {
            pq.add(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }
        System.out.println();
        System.out.println("Kth Largest/smallest: " + pq.peek());

    }
}
