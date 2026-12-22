// Linear search using method that searches for the target and returns index
public class LinearSearch1 {
    public static int search (int[] arr, int target) {

        for (int i = 0; i < arr.length; i++){

            if (arr[i] == target){
                return i;
            }
        }
    return -1;
}

public static void main (String[] args){
    int[] numbers = {10, 20, 30, 40, 50};
    
    int result = search(numbers, 40);

    if (result == -1) {
        System.out.println("Element not found");
    } else {
        System.out.println("Element found at index: " + result);
    }
}
}