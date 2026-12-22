public class LastOccurence {
    public static int findLast (int[] arr, int target){

        int lastIndex = -1;

        for(int i = 0; i < arr.length; i++){
            if (arr[i] == target){
                lastIndex = i;
            }
        }

        return lastIndex;
    }

    public static void main (String[] args){

        int[] numbers = {5, 10, 15, 10, 20, 10, 25};

        int result = findLast(numbers, 10);

        System.out.println("Last Occurence at Index: " + result);
    }
}