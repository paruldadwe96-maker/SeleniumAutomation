package module1;

import java.util.Scanner;

public class AreaoftraingleScannerProgram 
{
	public static void main(String[] args)
	  {
		Scanner s1=new Scanner(System.in);
		System.out.println("Please Enter Value of b");
		int b=s1.nextInt();
		System.out.println("Please Enter Value of h");
		int h=s1.nextInt();
		double area=0.5*b*h;
		System.out.println("Area of traingle is->"+area);
		
		
		Scanner s2=new Scanner(System.in);
		System.out.println("Please Enter Value of p");
		int p=s2.nextInt();
		System.out.println("Please Enter Value of q");
		int q=s2.nextInt();
		System.out.println("Please Enter Value of r");
		int r=s2.nextInt();
		double circumference=p+q+r;
		System.out.println("Circumference of traingle is->"+circumference);
		
		s1.close();
		s2.close();
	  }
}
