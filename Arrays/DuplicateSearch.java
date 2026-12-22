public class DuplicateSearch {
    public static void searchAll(int[] arr, int target){

        for (int i = 0; i < arr.length; i++){
            if (arr[i] == target){
                System.out.println("Element found at index: " + i);
            }
        }
    }

    public static void main (String[] args){
        int[] numbers = {10, 20, 30, 20, 50, 20};

        searchAll (numbers, 20);
        }
    }