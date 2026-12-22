public class ReverseArray {
    public static void reverse (int[] arr){

        int start = 0;
        int end = arr.length - 1;

        while (start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        System.out.println("Reversed Array: ");

        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void main (String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        reverse(numbers);
    }
}