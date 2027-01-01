package arrays;
public class RotateArray {

    static void main(String[] args) {

        int k=2;
        int n=6;
        for(int i=0;i<n;i++) {
            int ans=(k+i)%n;
            System.out.print(ans + " ");
        }
    }
}