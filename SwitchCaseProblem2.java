package module2;

import java.util.Scanner;

public class SwitchCaseProblem2
{
	public static void main(String []args)
	{
		
		switch (4545)
		{
			case 1: 
				System.out.println("Change Your Language");
			break;
			
			case 2 : System.out.println("Withdraw Money");
			break;
			
			case 3: System.out.println("Deposite Money");
			break;
			
			case 4: System.out.println("Change My Pin");
			break;
			
			case 5: System.out.println("Check Balance");
			break;
			
			default:
				System.out.println("Take your card out and insert again");
		}
}
}