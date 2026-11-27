package module2;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayProgramCopyValue 
{
  public static void main(String []args)
  {
	  Scanner s1=new Scanner(System.in);
	  int rollnoA []= new int [4];
	  rollnoA [0]= 10;
	  rollnoA [1]= 20;
	  rollnoA [2]= 30;
	  rollnoA [3]= 40;
	  
	  int rollnoB[]=new int [rollnoA.length];
	  for(int i=0; i<rollnoA.length; i++)
	  {
	  rollnoB[i]=rollnoA[i];
	  }
	  
	  System.out.print("This is my input array:");
	  System.out.println(Arrays.toString(rollnoA));
	  
	  System.out.print("This is my output array:");
	  System.out.println(Arrays.toString(rollnoB));
	  
	  
	  
  }
}
