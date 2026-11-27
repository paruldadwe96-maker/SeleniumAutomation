package module2;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapMethodsProgram 
{
	public static void main (String[]args)
	{
 Map<String,Integer>m1=new HashMap<String,Integer>();
 m1.put("Maths", 90);
 m1.put("Sci", 87);
 m1.put("SS", 87);
 m1.put("Hindi", 77);
 m1.put("Eng", 85);
 System.out.println(m1);
 
 Collection<Integer>i1=m1.values();
 
 Set<String> i2=m1.keySet();
 
 Set<Entry<String, Integer>>i3=m1.entrySet();
 
 System.out.println("Iterating values:");
 //for each loop
 for(Integer i4 : m1.values())
 {
	 System.out.println(i4);
 }
 
 System.out.println("Iterating keys:");
 for(  String i5    : m1.keySet())
 {
	 System.out.println(i5);
  }
 
 System.out.println("Iterating pair:");
 for( Entry<String, Integer> i6   : m1.entrySet())
 {
	 System.out.println(i6);
 }
 
 
	}
}
