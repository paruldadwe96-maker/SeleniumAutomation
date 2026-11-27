package module2;

class J3
{
     J3 ()
    {
    this (2000);	 
	System.out.println("1");
	}
     J3 (int a)
     {
 	System.out.println("2");
 	}
}
class J2 extends J3
{
     J2 () 
    {
    this(1000);	 
	System.out.println("3");
	}
     J2 (int a)
     {
    super ();
 	System.out.println("4");
 	}
}
public class J1 extends J2
{
	     J1 ()
	    {
	    this (100);
		System.out.println("5");
		}
	     J1 (int a)
	     {
	    super(); 
	 	System.out.println("6");
	 	}
	public static void main (String []args)
	{
		new J1();
	}
}
