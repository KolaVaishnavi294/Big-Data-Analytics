import java.util.*;
public class SetExample{
    public static void main(String[] args){
        Set<Integer> set=new HashSet<>();
        set.add(40);
        set.add(70);
        set.add(60);
        set.add(40);
        System.out.println("Elements are:"+set);
    }
}