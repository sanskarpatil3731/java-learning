public class FirstOccurence {
    public static int findFirst (int[] arr, int target){

        for (int i = 0; i < arr.length; i++){
            if (arr[i] == target){
                return i;
            }
        }

        return -1;
    }

    public static void main (String[] args){

        int[] numbers = {10, 20, 30, 20, 50, 30};

        int result = findFirst(numbers, 20);

        System.out.println("First Occurence at index: " + result);
    }
}