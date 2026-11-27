package module2;

import java.util.HashSet;
import java.util.Set;

public class SetProp 
{
	public static void main(String[] args)
	{
		Set <String>s1= new HashSet <String> ();
		s1.add("Anu");
		s1.add("Aisha");
		s1.add("Amol");
		s1.add("Anushree");
		System.out.println(s1);
		
		Set <String>s2= new HashSet <String> ();
		s2.add("Priti");
		s2.add("Pooja");
		s2.add("Anuj");
		s2.add("Sima");
		
		s1.addAll(s2);
		System.out.println("New s1:"+s1);
		
		boolean b1=s1.contains("Amol");
		System.out.println(b1);
		
		System.out.println(s1.containsAll(s2));
		
		System.out.println(s2.isEmpty());
		
		//s2.clear();
		//System.out.println(s2);
		System.out.println(s1.remove("Anu"));
		System.out.println(s1.removeAll(s2));
		System.out.println(s1.equals(s2));
		
	}
	
}
