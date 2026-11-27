package module2;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayProgramCopyValue2 
{
 public static void main (String []args)
 {
	 Scanner s1= new Scanner(System.in);
	 System.out.println("Please enter the value of index:");
	 
	 int rollnoA []= new int[s1.nextInt()];
	 int rollnoB[]=new int [rollnoA.length];
	 for(int i=0; i<rollnoA.length; i++)
	 {
		 System.out.println("Please enter the value at index->"+i);
		 rollnoA[i]=s1.nextInt();
		
		rollnoB[i]=rollnoA[i];
	 }
	
	 System.out.print("this is the input:");
	 System.out.println(Arrays.toString(rollnoA));
	 
	 System.out.print("this is the output:");
	 System.out.println(Arrays.toString(rollnoB));
	 
 }
}
