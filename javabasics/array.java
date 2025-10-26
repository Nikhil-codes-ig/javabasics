import java.util.*;

public class array {

    public static void arr1(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] + 1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the elements of array");
        int arr[] = { 1, 2, 3 };
        arr1(arr);
        // arr[0]=sc.nextInt();
        // arr[1]=sc.nextInt();
        sc.close();
        // System.out.println(arr[0]);
        // System.out.println(arr[1]);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
