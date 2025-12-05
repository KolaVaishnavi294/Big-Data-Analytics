//queue program
import java.util.*;
class QueueExample
{
    public static void main(String[] args)
    {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);   // Enqueue
        queue.add(20);
        queue.add(30);
        System.out.println("Queue Elements added: "+queue);
        int removed = queue.remove();  // Dequeue
        System.out.println("Removed element: "+removed);
        System.out.println("Queue Elements after removed one element: "+queue);
        int front = queue.peek();     // Peek
        System.out.println("Peek element: "+front);
        boolean empty = queue.isEmpty();
        System.out.println("Is Empty or not: "+empty);
        int size = queue.size();
        System.out.println("Size of queue is: "+size);
    }}
