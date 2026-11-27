package module2;

import java.util.Arrays;

public class ArraysEquals 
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
		  B[3]= 45;
		  //B[4]=50;
		  
	  if(A.length==B.length)
	  {
		  
	for (int i=0; i<A.length; i++)
	{
       if(A[i]==B[i])
		{
    
		 System.out.println("Arrays are equals for index "+ i);
		}
       else
       {
    	  System.out.println("Arrays are not equals "+ i); 
       }
	}
	  }
    else
       {
    	System.out.println("Length are not same ");   
       }
	}
	

}
