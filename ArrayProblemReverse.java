package module2;

import java.util.Arrays;

public class ArrayProblemReverse 
{
  public static void main (String[] args)
  {
	  int array1[]= new int[5];
	  array1[0]= 10;  
	  array1[1]= 20;  
	  array1[2]= 30;  
	  array1[3]= 40;  
	  array1[4]= 50;  
	  
	  int array2[]= new int[array1.length];
	  
	  for (int i=0, j=array2.length-1; i<array1.length; i++,j--)
	  {
		  array2[j]=array1[i];
	  }
	  System.out.println("Input Values:");
	  System.out.println(Arrays.toString(array1));
	  
	  System.out.println("Output Values:");
	  System.out.println(Arrays.toString(array2));
  }
}
