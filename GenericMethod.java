class Util
{
    public static <T> T getValue(T item)
    {
        return item;
    }
}
public class GenericMethod
{
    public static void main(String[] args)
    {
        System.out.println(Util.getValue("Hi"));
        System.out.println(Util.getValue(50));
    }
}
