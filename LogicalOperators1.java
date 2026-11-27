package module1;

public class LogicalOperators1 
{
	public static void main(String []args)
	{
		int age=34;
		char gender='M';
		int salary=30000;
		
		if((age>=21 && gender=='M') && salary>15000)
		{
			System.out.println("You can participate in Hockey");		
			
		}
		
		else
		{
			System.out.println("You can't participate in Hockey");
		}
		
	}
}
