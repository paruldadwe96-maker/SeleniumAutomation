package module2;

import java.util.Scanner;

public class ScannerClass_ForLoop
{
   public static void main(String []args) 
   {
	   
	   Scanner s1=new Scanner(System.in);
	   System.out.println("Please Enter value:");
	   int n=s1.nextInt();
	   
	   for(int j=0; j<=n; j++)
	   {
       System.out.println(j);
       
	   }
	   
	   s1.close();
   }
}
