public class SecMin {
    public static void findSecMin (int [] arr){

            int min = arr[0];

        for (int i = 0; i < arr.length; i++){
            if (arr[i] < min){
                min = arr[i];
            }
        }
        int secMin = Integer.MAX_VALUE;
        boolean found = false;

        for (int i = 0; i < arr.length; i++){
            if (arr[i] > min && arr[i] < secMin){
                secMin = arr[i];
                found = true;
            }
        }
        if (found){
            System.out.println("Second Minimum Element: " + secMin);
        } else {
            System.out.println("Element not exists.");
        }
    }
        
    public static void main (String[] args){
        int [] numbers = {40, 10, 30, 5, 20, 15};

        findSecMin (numbers);
    }
}