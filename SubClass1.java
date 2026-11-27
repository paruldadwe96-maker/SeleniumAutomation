package module2;

public class SubClass1 extends SuperClass1
{
	static void m3()
	 {
		 System.out.println("This is Sub Class");
	 }
	
	 void  m6()
	 {
		 System.out.println("This is Non static method 6"); 
	 }
	public static void main(String[] args)
	{
		m1();
		m2();
		m3();
		SupperMostClass1 s1=new SupperMostClass1 ();
		s1.m4();
		SuperClass1 s2=new SuperClass1();
		s2.m5();
		SubClass1 s3=new SubClass1();
		s3.m6();
	}
}
