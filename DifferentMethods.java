package module1;

public class DifferentMethods 
{
	static void add()
	{
		
		System.out.println("Addition");
	}
	 void sub()
	{
		 System.out.println("Subtration");
		
	}
public static void main(String [] args)
{
	add();
	DifferentMethods d1=new DifferentMethods();
	d1.sub();
}
}
