package module2;

import java.util.Arrays;

public class ArrayProgramReverseDouble 
{
	public static void main (String[] args)
	{
		double Value1[]= new double [4];
		Value1[0]= 12.1;
		Value1[1]= 12.5;
		Value1[2]= 12.89;
		Value1[3]= 12.74;
		
		double Value2[]= new double [Value1.length];
		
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
