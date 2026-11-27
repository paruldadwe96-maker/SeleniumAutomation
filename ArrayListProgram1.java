package module2;

import java.util.ArrayList;

public class ArrayListProgram1 
{
public static void main(String[] args)
{
	ArrayList<String> a1= new ArrayList<String>();
	a1.add("Ram");
	a1.add("Arjun");
	a1.add("Gopal");
	a1.add("Saranya");
	System.out.println(a1);
	
	ArrayList<String> a2= new ArrayList<String>();
	a2.add("Shivam");
	a2.add("Rahul");
	a2.add("Nita");
	a2.add("Manisha");
	System.out.println(a2);
	
	System.out.println(a1.equals(a2));
	
	a1.addAll(3,a2);
	System.out.println("Updated A1:"+ a1);
	
	System.out.println(a1.contains("Nita"));
	System.out.println(a1.containsAll(a2));
	
	 a1.remove(1);
	 a1.removeAll(a2);
	 System.out.println(a1);
	
	boolean b1=a2.isEmpty();
	System.out.println(b1);
	
	 a2.clear();
	 System.out.println(a2);
	
	
	 
	 
}




}
