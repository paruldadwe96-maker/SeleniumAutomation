package module1;

import java.util.Scanner;

public class AreaOfRectangleScannerProgram 
{
	public static void main(String[] args)
	  {
		Scanner s1=new Scanner(System.in);
		System.out.println("Please Enter Value of a");
		int a=s1.nextInt();
		System.out.println("Please Enter Value of b");
		int b=s1.nextInt();
		double area=a*b;
		System.out.println("Area of rectangle is->"+area);
		
		
		Scanner s2=new Scanner(System.in);
		System.out.println("Please Enter Value of p");
		int p=s2.nextInt();
		System.out.println("Please Enter Value of q");
		int q=s2.nextInt();
	    double circumference=2*(p+q);
		System.out.println("Circumference of rectangle is->"+circumference);
		
		s1.close();
		s2.close();
	  }
}
