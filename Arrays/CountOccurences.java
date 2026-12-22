public class CountOccurences {
    public static int countOccurences (int[] arr, int target){

        int count = 0;

        for (int i = 0; i < arr.length; i++){
            if (arr[i] == target){
                count++;
            }
        }
        return count;
    }

public static void main (String[] args){

    int[] numbers = {10, 20, 30, 10, 30, 10};

    int result = countOccurences (numbers, 10);

    System.out.println("Total Occurences: " + result);
}
}