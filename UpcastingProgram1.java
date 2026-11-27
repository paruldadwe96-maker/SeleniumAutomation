package module2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class UpcastingProgram1
{
public static void main(String[] args)
{
	List<Integer> l1= new ArrayList<Integer> ();
	l1.add(800);
	l1.add(541);
	l1.add(754);
	l1.add(500);
	System.out.println(l1);
	
	List<Integer> l2= new ArrayList<Integer> ();
	l2.add(789);
	l2.add(456);
	l2.add(897);
	l2.add(600);
	System.out.println(l2);
	
	l1.addAll(l2);
	System.out.println("New l1:"+l1);
	
	boolean b1= l1.containsAll(l2);
	System.out.println(b1);
	
	Iterator<Integer> i1= l1.iterator ();
	while(i1.hasNext())
	{
		System.out.println(i1.next());
	}
	
}
}
