package SearchingandSorting.Searching;

public class LinearSearch {

    public static void main(String[] args) {
        int[] numbers = { 5, 10, 15, 20, 25, 30 };

        int target = 20;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == target) {
                System.out.println("Number found at index: " + i);
                break;
            }
        }
    }
}
