import java.util.HashSet;

public class hashset {
    public static void main(String[] args) {
        // Initialize a HashSet to store unique elements
        HashSet<Integer> numberSet = new HashSet<>();
        
        // Add elements to the HashSet
        numberSet.add(10);
        numberSet.add(10);  // Duplicate will be ignored
        numberSet.add(20);
        numberSet.add(30);
        
        // Print the HashSet
        System.out.println("HashSet elements: " + numberSet);
        
        // Example of checking if an element exists
        System.out.println("Does set contain 20? " + numberSet.contains(20));
        
        // Example of removing an element
        numberSet.remove(10);
        System.out.println("After removing 10: " + numberSet);
        
        // Example of checking size
        System.out.println("Size of set: " + numberSet.size());
    }
}