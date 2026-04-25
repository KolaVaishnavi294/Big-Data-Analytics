class Test
{
    // Generic method
    public <T> void show(T item)
    {
        System.out.println("Item: " + item);
    } 
}
public class GenericMethodDemo
{
    public static void main(String[] args)
    {
        Test t = new Test();
        t.show("Hello");     // String
        t.show(100);         // Integer
        t.show(12.5);        // Double
    } 
}