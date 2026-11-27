package module2;

import java.util.Arrays;

public class ArrayEquals2 
{
	public static void main (String[] args)
	  {
		  int A[]= new int[4];
		  A[0]= 10;
		  A[1]= 20;
		  A[2]= 30;
		  A[3]= 45;
		  
		  int B[]= new int[4];
		  B[0]= 10;
		  B[1]= 20;
		  B[2]= 30;
		  B[3]= 450;
	  
	
	if(Arrays.equals(A, B))
	{
		System.out.println("Arrays are equals");
	}
	else
	{
		System.out.println("Arrays are not equals");
	}
}
}
