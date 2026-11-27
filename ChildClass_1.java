package module2;

public class ChildClass_1 implements Parent1,Parent2 
{
  public static void main(String [] args)
  {
	  Parent1 c1=new ChildClass_1();
	  c1.method1();
	  
  }

	public void method2() 
	{
		System.out.println("Real logic 1");
		
	}

	
	public void method1() 
	{
		System.out.println("Real logic 2");
	}

}
