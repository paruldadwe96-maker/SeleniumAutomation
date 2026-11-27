package module2;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;


public class MapMethods1 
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
  
  Set<Entry<String, Integer>>i2=m1.entrySet();
  
 Iterator<Entry<String,Integer>>i4=i2.iterator();
 {
	 while(i4.hasNext())
	 {
		 System.out.println(i4.next()); 
	 }
 }
}
}