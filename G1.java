package module2;
class G3
{
	static void method6()
	{
		System.out.println("Concerete Method:4");
	}
	
	static void method7()
	{
		System.out.println("Concerete Method:5");
	}
}
abstract class G2 extends G3
{
	abstract void method2();
	abstract void method3();
	
	static void method4()
	{
		System.out.println("Concerete Method:2");
	}
	
	static void method5()
	{
		System.out.println("Concerete Method:3");
	}
}

public class G1 extends G2
{
	static void method1()
	{
		System.out.println("Concerete Method:1");
	}
public static void main(String []args)
{
	
}

void method2() 
{
	
	System.out.println("Real logic 1");
}

void method3() 
{
	
	System.out.println("Real logic 2");
}
}
