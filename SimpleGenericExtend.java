// Parent generic class
class Parent<T>
{
    T data;
    Parent(T data)
    {         
        this.data = data;     
    }
    void show()
    {
        System.out.println("Data: " + data);       
    }   
}
// Child generic class extending parent generic class
class Child<T> extends Parent<T>
{
    Child(T data)
    {     
     super(data);   // calling parent constructor   
    }  
}
// Main class
public class SimpleGenericExtend
{
    public static void main(String[] args)
    {
        Child<String> c1 = new Child<>("Hello");
        c1.show();
        Child<Integer> c2 = new Child<>(123);
        c2.show();
    }
}
