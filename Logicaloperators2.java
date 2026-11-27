package module1;

public class Logicaloperators2 
{
	public static void main(String []args)
	{
		int age=34;
		char gender='M';
		int salary=30000;
		
		if((age>=21 && gender=='F') || salary>40000)
		{
			System.out.println("You can participate in Hockey");		
			
		}
		
		else
		{
			System.out.println("You can't participate in Hockey");
		}
		
	}
}
