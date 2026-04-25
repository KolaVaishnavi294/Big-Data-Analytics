public class WrapperDemo
{
    public static void main(String[] args)
    {
       int a = 10;
        Integer obj = a;  // Auto-boxing
        System.out.println("Wrapper object: " + obj);
         Integer b = 50;
        int value = b;    // Auto-unboxing
        System.out.println("Primitive value: " + value);
        // String to int conversion
        int num = Integer.parseInt("123");
        System.out.println("String to int: " + num);    
    } 
}
