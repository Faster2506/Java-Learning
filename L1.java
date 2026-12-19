import java.util.*;

public class L1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        //average(sc);
        //max_min(sc);
        //duplicate(sc);
    }

    public static void average(Scanner sc){
        int arr[] = new int[5];
        int sum = 0;

        System.out.println("Enter numbers to calculate average: ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        double average = (double)sum / arr.length;
        System.out.println("Average of the numbers is: " + average);
    }


    public static void max_min(Scanner sc){
        int arr[] = new int[5];

        System.out.println("Enter numbers for the array: ");
        for(int i = 0;i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int maximum = arr[0];
        int minimum = arr[0];

        for(int i=1; i<arr.length;i++){
            if(arr[i]>maximum){
                maximum = arr[i];
            }
            if(arr[i]<minimum){
                minimum = arr[i];
            }
        }

        System.out.println("Maximum number is: " + maximum);
        System.out.println("Minimum number is: " + minimum);

    }
    public static void duplicate(Scanner sc){
        int arr[] = new int[5];

        System.out.println("Enter numbers for the array: ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int dup = 0;

        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    dup = arr[i];
                    System.out.println("Duplicate number is: " + dup);
                }
            }
        }
    }
}