package module2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;


public class WhileLoopProgram 
{
public static void main(String []args)
{
	ArrayList<String> a1= new ArrayList<String>();
	a1.add("Arun");
	a1.add("Ram");
	a1.add("Mayuri");
	System.out.println(a1);
	
	Iterator<String>i1= a1.iterator();
	System.out.println("Iteration using Iterator:");
	while(i1.hasNext())
	{
  
		System.out.println(i1.next());
}
	
	
	ListIterator<String>i2=a1.listIterator();
	System.out.println("Iteration using ListIterator in forward:");
	while(i2.hasNext())
	{
  
		System.out.println(i2.next());
}
	System.out.println("Iteration using ListIterator in Backward:");
	while(i2.hasPrevious())
	{
  
		System.out.println(i2.previous());
}
}
}
