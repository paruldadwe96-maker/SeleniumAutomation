package module1;

public class IfBlock2 
{
	public static void main (String[] args)
	{
		int a=10;
		int b=20;
		System.out.println("Start of the block");
		if(a<12)//true
		{
		System.out.println("Statement 1");
	}
		if(a<b)//true
		{
		System.out.println("Statement 2");
	}
		if(a==b)//false
		{
		System.out.println("Statement 3");
	}
		if(a<=b)//true
		{
		System.out.println("Statement 4");
	}
		if(a>=b)//false
		{
		System.out.println("Statement 5");
	}
		if(a!=b)//true
		{
		System.out.println("Statement 6");
	}
		System.out.println("End of the block");
	}
}
