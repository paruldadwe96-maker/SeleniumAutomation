package module2;

public class ConstructorProgram5 
{
	ConstructorProgram5(double a, int b)
	{
		this (100);
		System.out.println("3");
	}
	
	ConstructorProgram5()
	{
		this(14.2,55);
		System.out.println("2");
	}
	
	ConstructorProgram5(int z)
	{
		System.out.println("1");
	}
	
	public static void main(String []args)
	{
		new ConstructorProgram5();
	}
	
	}

