package module2;

import java.util.Arrays;

public class Anagram1
{
  public static void main(String[] args)
  {
	  String a= "act";
	  String b="cat";
	  
	  if(a.length()!=b.length())
	  {
		  System.out.println("Never be an anagram");
	  }
	  else
	  {
		  char [] c1=a.toCharArray();
		  char [] c2=b.toCharArray();
	  
	  Arrays.sort(c1);
	  Arrays.sort(c2);
	  
	  System.out.println("After sorting 1st string->"+Arrays.toString(c1));
	  System.out.println("After sorting 2nd string->"+Arrays.toString(c2));
	  if(Arrays.equals(c1, c2))
	  {
		  System.out.println("It is a anagram");
	  }
	  else
	  {
		  System.out.println("It is not a anagram"); 
	  }
  }
	  
  }
}
