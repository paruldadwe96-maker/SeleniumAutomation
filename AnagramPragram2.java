package module2;

import java.util.Arrays;

public class AnagramPragram2 
{
	public static void main (String[] args)
{
	String s1="spare";
	String s2="pears";
	
	if(s1.length()!=s2.length())
	{
		System.out.println("Never be an Anagram");
	}
	else
	{
		char [] c1=s1.toCharArray();
		char [] c2=s2.toCharArray();
		
	    System.out.println(c1);
		System.out.println(c2);
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		
		 System.out.println("after sorting 1st string->"+Arrays.toString(c1));
		 System.out.println("after sorting 2ndst string->"+Arrays.toString(c2));
		 
		 if (Arrays.equals(c1, c2))
		 {
		  System.out.println( "Its an Anagram"); 
		 }
		 
		else
		 {
			System.out.println( "Its not an Anagram"); 
		 }
}
	}


		 
		
		
	
	
	
	
	
	
	
	
	
	
	
	
}
}
