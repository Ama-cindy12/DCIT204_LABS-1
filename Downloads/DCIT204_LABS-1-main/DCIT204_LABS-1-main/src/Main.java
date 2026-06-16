import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter size of elements:");
        int size = scanner.nextInt();
        int[]arr=new int[size];
        System.out.println( "Enter " + size + " elements :");
        for(int i = 0; i<  size; i++){
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }
        System.out.print("Enter target value: ");
        int target = scanner.nextInt();
        int linearResult = Algorithms.linearSearch(arr, target);

        System.out.println("Linear Search Result:");

        if (linearResult != -1) {
            System.out.println("Target found at index " + linearResult);
        } else {
            System.out.println("Target not found");
        }

        Arrays.sort(arr);
        int binaryResult = Algorithms.binarySearch(arr, target);
        System.out.println("Binary Search Result:");

        if (binaryResult != -1) {
            System.out.println("Target found at index " + binaryResult);
        } else {
            System.out.println("Target not found");
        }


    }

}