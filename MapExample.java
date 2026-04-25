// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

public class MapExample {
   public MapExample() {
   }

   public static void main(String[] var0) {
      HashMap var1 = new HashMap();
      var1.put(1, "Apple");
      var1.put(2, "Banana");
      var1.put(3, "Cherry");
      System.out.println("Map: " + String.valueOf(var1));
      System.out.println("Value for key 2: " + (String)var1.get(2));
      var1.remove(1);
      System.out.println("After removing key 1: " + String.valueOf(var1));
      System.out.println("Contains key 3? " + var1.containsKey(3));
      System.out.println("Contains value 'Banana'? " + var1.containsValue("Banana"));
      System.out.println("Size of map: " + var1.size());
      System.out.println("Is map empty? " + var1.isEmpty());
      System.out.println("Iterating through map:");

      for(Map.Entry var3 : var1.entrySet()) {
         PrintStream var10000 = System.out;
         String var10001 = String.valueOf(var3.getKey());
         var10000.println(var10001 + " → " + (String)var3.getValue());
      }

      System.out.println("All keys: " + String.valueOf(var1.keySet()));
      System.out.println("All values: " + String.valueOf(var1.values()));
      System.out.println("All key-value pairs : " + String.valueOf(var1.entrySet()));
      var1.clear();
      System.out.println("After clear: " + String.valueOf(var1));
   }
}
