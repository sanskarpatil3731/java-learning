import java.util.Scanner;

public class Array {
    public static void main (String[] args){

        Scanner sc = new Scanner (System.in);

        System.out.println("Enter Array Size");
        int n = sc.nextInt();

        int[] numbers = new int[n];
        
        System.out.println("Enter " + n + " numbers");
        
        for (int i = 0; i < numbers.length; i++){
            numbers[i] = sc.nextInt();
        }

        System.out.println("Enter element to search: ");
        int target = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] == target){
                found = true;
                break;
            }
        }

        if (found){
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}
