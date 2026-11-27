                                                                                                                                                                                package module2;

public class ASForVariables1
{
public static int a=10;
protected static int b=10;
static int c=10;
private static int d=10;

public static void m1()
{
	System.out.println("m1");
}

protected static void m2()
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
	m2();
	m3();
	m4();
	System.out.println(a);
	System.out.println(b);
	System.out.println(c);
	System.out.println(d);
}
	
}
