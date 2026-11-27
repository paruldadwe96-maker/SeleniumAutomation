package module2;

import java.util.Arrays;

public class ArrayProgramReverseChar 
{
	public static void main (String[] args)
	{
		char Value1[]= new char [4];
		Value1[0]= 'A';
		Value1[1]= 'B';
		Value1[2]= 'C';
		Value1[3]= 'D';
		
		char Value2[]= new char [Value1.length];
		
		for (int i=0, j=Value2.length-1; i<Value1.length; i++, j--)
		{
			Value2[j]=Value1[i];
		}
		System.out.print("Input Values:");
		  System.out.println(Arrays.toString(Value1));
		  
		  System.out.print("Output Values:");
		  System.out.println(Arrays.toString(Value2));
	}
}
