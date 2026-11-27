package module1;

import java.util.Scanner;

public class AreaOfSquareScannerProgram 
{
	public static void main(String[] args)
	  {
		Scanner s1=new Scanner(System.in);
		System.out.println("Please Enter Value of a");
		int a=s1.nextInt();
		double area=a*a;
		System.out.println("Area of square is->"+area);
		
		
		Scanner s2=new Scanner(System.in);
		System.out.println("Please Enter Value of p");
		int p=s2.nextInt();
		double circumference=4*a;
		System.out.println("Circumference of square is->"+circumference);
		
		s1.close();
		s2.close();
	  }
}
