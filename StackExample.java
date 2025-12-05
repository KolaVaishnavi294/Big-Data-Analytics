//stack program
import java.util.*;
class StackExample
{
  public static void main(String args[])
  {
    Stack<Integer> st=new Stack<Integer>();
    st.push(10);
    st.push(20);
    System.out.println("Stack elements(pushed): "+st);
    System.out.println("Popped element in stack is: "+st.pop());
    System.out.println("After Popped the element in stack is: "+st);
    st.push(30);
    st.push(40);
    System.out.println("Stack elements(pushed): "+st);
    System.out.println("Peek element: "+st.peek());
    System.out.println("Size of the stack: "+st.size());
    System.out.println("Stack empty or not: "+st.isEmpty());
  }
}