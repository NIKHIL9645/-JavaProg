package Interview_Codes.Arryas;

public class Find_Max_element {
    static void main() {

        int arr[] = {7, 10, 4, 10, 6, 5, 2};


        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("MAX is : " + max);
    }
}
