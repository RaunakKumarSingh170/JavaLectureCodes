import java.util.ArrayList;
import java.util.List;

public class BasicArrayQn {
    public static void main(String[] args) {
        // Original array with positive and negative integers
        int[] numbers = {12, -7, 5, -3, 9, -15, 20, -1};

        // List to store negative numbers temporarily
        List<Integer> negativesList = new ArrayList<>();

        // Iterate through the array
        for (int num : numbers) {
            if (num < 0) {
                negativesList.add(num);
            }
        }

        // Convert List back to array
        int[] negativesArray = new int[negativesList.size()];
        for (int i = 0; i < negativesList.size(); i++) {
            negativesArray[i] = negativesList.get(i);
        }

        // Print the result
        System.out.print("Negative numbers: ");
        for (int n : negativesArray) {
            System.out.print(n + " ");
        }
    }
}