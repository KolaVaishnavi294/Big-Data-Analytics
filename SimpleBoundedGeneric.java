// Class with bounded type parameter
// T must be a subclass of Number
class NumberBox<T extends Number>
{
    T value;
    NumberBox(T value)
    {
        this.value = value;
    }
    void show()
    {
        System.out.println("Value: " + value);
    } 
}
// Main class
public class SimpleBoundedGeneric
{
    public static void main(String[] args)
    {
        NumberBox<Integer> n1 = new NumberBox<>(10);
        n1.show();
        NumberBox<Double> n2 = new NumberBox<>(12.5);
        n2.show();
        // NumberBox<String> n3 = new NumberBox<>("Hello");  // ❌ Not allowed
    } 
}
