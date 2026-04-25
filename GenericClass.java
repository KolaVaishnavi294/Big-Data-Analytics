// Generic class with type parameter T
class Box<T>
{
    private T value;
    // Method to set the value
    public void set(T value)
    {
      this.value = value;    
    }
    // Method to get the value
    public T get() 
    {          
      return value;
    }   
}
public class GenericClass
{
    public static void main(String[] args)
    {
        // Box for Integer
        Box<Integer> intBox = new Box<>();
        intBox.set(10);
        System.out.println("Integer Value: " + intBox.get());
        // Box for String
        Box<String> strBox = new Box<>();
        strBox.set("Hello");
        System.out.println("String Value: " + strBox.get());
    } 
} 

