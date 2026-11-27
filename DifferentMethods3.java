package module1;

public class DifferentMethods3 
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
		DifferentMethods3 d1=new DifferentMethods3();
		d1.sub();
		DifferentMethods3 d2=new DifferentMethods3();
		d2.sub();
		
	}
}
