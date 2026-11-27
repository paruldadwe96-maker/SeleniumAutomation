package module1;

import java.util.Scanner;


public class AreaOfCircleScannerProgram 
{
  public static void main(String[] args)
  {
	Scanner s1=new Scanner(System.in);
	System.out.println("Please Enter Value of Radius");
	int radius=s1.nextInt();
	double area=Math.PI*radius*radius;
	System.out.println("Area of circle is->"+area);
	
	
	Scanner s2=new Scanner(System.in);
	System.out.println("Please Enter Value of Radius");
	int radius2=s2.nextInt();
	double circumference=2*Math.PI*radius;
	System.out.println("Circumference of circle is->"+circumference);
	
	s1.close();
	s2.close();
  }

}
