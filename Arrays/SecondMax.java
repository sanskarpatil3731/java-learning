public class SecondMax {

    public static void findSecMax(int[] arr) {

        if (arr.length < 2) {
            System.out.println("Second largest element does not exist");
            return;
        }

        int max = arr[0];

        // First loop: Find maximum
        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int secMax = Integer.MIN_VALUE;
        boolean found = false;

        // Second loop: Find second largest distinct element
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < max && arr[i] > secMax) {
                secMax = arr[i];
                found = true;
            }
        }

        if (found) {
            System.out.println("Second Largest Element: " + secMax);
        } else {
            System.out.println("Second largest distinct element does not exist");
        }
    }

    public static void main(String[] args) {

        int[] numbers = {10, 25, 40, 15, 60, 35};

        findSecMax(numbers);
    }
}