package module1;

public class DifferentMethods2 
{
	static void add()
	{
		
		System.out.println("Addition");
	}
	 void sub()
	{
		 System.out.println("Subtration");
		
	}
	 void mul()
		{
			 System.out.println("Multiplication");
			
		}
	public static void main(String [] args)
	{
		add();
		DifferentMethods2 d1=new DifferentMethods2();
		d1.sub();
		d1.mul();
		
	}
}
