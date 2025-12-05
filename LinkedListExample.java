//LinkedList example
import java.util.*; 
class LinkedListExample
{
    public static void main(String[] args)
    {
        LinkedList<Integer> list = new LinkedList<>();    // Create LinkedList
        // Adding elements
        list.add(10);            // add at end
        list.add(20);
        System.out.println("Elements in Linkedlist after add: "+list);
        list.addFirst(5);
        System.out.println("Elements after adding at first: "+list);
        list.addLast(30);
        System.out.println("Elements after adding at last: " + list);
        // Removing elements
        System.out.println("Removed is: "+list.remove());
        System.out.println("Removes last element(removeLast) is: "+list.removeLast());
        System.out.println("List after removals: " + list);   
        // Accessing elements
        int value = list.get(0);   // get first element
        System.out.println("Element at index 0: " + value);
        // Updating element
        list.set(0, 100);         // set new value
        System.out.println("List after update: " + list);
        // Checking size
        System.out.println("Size of list: " + list.size());
        // Check if empty
        System.out.println("Is list empty? " + list.isEmpty());
        // Search
        System.out.println("Contains 20? " + list.contains(20));
        // Clear all
        list.clear();
        System.out.println("List after clear: " + list);
    }
}
