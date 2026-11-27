package module2;

class Y3
{
	Y3(String name, char gender)
	{
	System.out.println("Grand Parent Cons");
	}
}

class Y2 extends Y3
{
	Y2(int rollno, double balance) 
	{
	super ("Raj", 'M');	
	System.out.println("Parent Cons");
	}
}

public class Y1 extends Y2
{
	 Y1()
	    {
		super (25,15.2);
		System.out.println("Child Cons");
	    }

	public static void main (String []args)
	{
		new Y1();
	}
	
	
	
	
}
