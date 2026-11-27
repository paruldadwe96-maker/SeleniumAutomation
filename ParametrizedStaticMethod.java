package module1;

public class ParametrizedStaticMethod 
{
	ParametrizedStaticMethod (int a,String b,char c,boolean d)
	{
		
		System.out.println("Constructor");
	}
	static void add(int a, int b)
	{
		int c=a+b;
		System.out.println(c);
		
	}
	static void sub(int a, int b)
	{
		int c=a-b;
		System.out.println(c);
		
	}
	void mul(int a, double b)
	{
		double c=a*b;
		System.out.println(c);
		
	}
	 public static void main(String[] args) //Parametrized Method
	    {
		 add(200,300);
		 sub(500,100);
		 ParametrizedStaticMethod m1=new ParametrizedStaticMethod(10,"Parul",'A',true);
		 m1.mul(10,4.2);
		 
	    }
}
