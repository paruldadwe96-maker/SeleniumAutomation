package module1;

import module2.ASForMethods3;

public class AS1 
{
public static void m1()
		{
			System.out.println("m1");
		}
		
		protected void m2()
		{
			System.out.println("m2");
		}
		
	  static void m3()
		{
			System.out.println("m3");
		}
		
		private static void m4()
		{
			System.out.println("m4");
		}
		
		public static void main (String [] args)
		{
			m1();
			ASForMethods3 A1=new ASForMethods3 ();
		    A1.m2();
			m3();
			m4();
		}
}
