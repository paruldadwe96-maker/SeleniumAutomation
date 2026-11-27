package module2;

import java.util.Arrays;

public class ArrayPragramReverseString 
{
public static void main (String[] args)
{
	String Name1[]= new String[3];
	Name1[0]= "Ram";
	Name1[1]= "Raj";
	Name1[2]="Ravi";
	
	String Name2[]= new String[Name1.length];
	
	for(int i=0,j=Name2.length-1; i<Name1.length; i++,j--)
	{
		Name2[j]=Name1[i];
	}
	System.out.print("Input Values:");
	  System.out.println(Arrays.toString(Name1));
	  
	  System.out.print("Output Values:");
	  System.out.println(Arrays.toString(Name2));
}

}
