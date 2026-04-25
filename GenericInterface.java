// Generic Interface
interface Container<T> {
    T getItem();
    void setItem(T item);
}
// Generic Class implementing the Generic Interface
class Box<T> implements Container<T> {
    private T item;
    public void setItem(T item) {
        this.item = item;
    }
    public T getItem() {
        return item;
    } 
    }
    // Main Class
public class GenericInterface {
    public static void main(String[] args) {
        // Using generic class with String
        Box<String> stringBox = new Box<>();
        stringBox.setItem("Hello Generics");
        System.out.println("String value: " + stringBox.getItem());
        // Using generic class with Integer
        Box<Integer> intBox = new Box<>();
        intBox.setItem(100);
        System.out.println("Integer value: " + intBox.getItem());
    } 
}