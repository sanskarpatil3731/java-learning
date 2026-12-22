public class MaxMin {
    public static void findMaxMin(int[] arr){

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max){
                max = arr[i];
            }

            if (arr[i] < min){
                min = arr[i];
            }
        }
        
        System.out.println("Maximum element: " + max);
        System.out.println("Minimum element: " + min);

    }

    public static void main (String[] args){

        int [] numbers = {15, 8, 45, 2, 67, 23, 90, 4};

        findMaxMin(numbers);
    }
        
}