import java.util.*;
class SetExample
{
    public static void main(String[] args)
    {
        Set<Integer> set = new HashSet<>();  // Creating a HashSet
        // Adding elements
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20); // duplicate -> will NOT be added
        System.out.println("Set after adding elements: " + set);
        // Removing element
        set.remove(10);
        System.out.println("After removing 10: " + set);
        // Searching
        System.out.println("Contains 20? " + set.contains(20));
        // Size
        System.out.println("Size of set: " + set.size());
        //empty or not
        System.out.println("Is Empty or not: " + set.isEmpty());
        // Loop through set
        System.out.print("Set elements: ");
        for (int x : set) {
            System.out.print(x + " ");
        }
        // Clear all
        set.clear();
        System.out.println("\nAfter clear: " + set);
    } }
