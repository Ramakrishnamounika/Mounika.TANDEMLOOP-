import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter the number of elements in the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

       
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {   
            arr[i] = sc.nextInt();
        }
         System.out.println("enter n : ");
        int n = sc.nextInt();
        int[] count = new int[n + 1];

        
        for (int i = 0; i < arr.length; i++) {    
            for (int j = 1; j <= n; j++) {        
                if (arr[i] % j == 0) {
                    count[j]++;
                }
            }
        }

        
        System.out.print("{");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + ": " + count[i]);
            if (i < n) System.out.print(", ");
        }
        System.out.print("}");
    }
}
