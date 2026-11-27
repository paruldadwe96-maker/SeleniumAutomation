package module1;

public class LogicalORNOT 
{
	public static void main(String []args)
	{
		int age=30;
		char gender='M';
		int salary=30000;
		
		if(!(( gender=='F'&& salary<15000) || age>40))
		{
			System.out.println("You can participate in Hockey");		
			
		}
		
		else
		{
			System.out.println("You can't participate in Hockey");
		}
		
	}
}
