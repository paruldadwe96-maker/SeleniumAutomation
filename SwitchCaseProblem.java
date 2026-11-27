package module2;

import java.util.Scanner;

public class SwitchCaseProblem 
{
	public static void main(String []args)
	{
		Scanner s1=new Scanner (System.in);
		System.out.println("Press Option 1  Change Your Language");	
		System.out.println("Press Option 2  Withdraw Money");	
		System.out.println("Press Option 3  Deposite Money");	
		System.out.println("Press Option 4  Change My Pin");	
		System.out.println("Press Option 5  Check Balance");
		
		int selection=s1.nextInt();
		switch (selection)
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
