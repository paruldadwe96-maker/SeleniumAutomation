package module2;

public class ChildClass1 extends ParentClass1
{

	static void searchingproduct()
	{
	System.out.println("Search Product");	
	}
	
	void addtocart()
	{
		System.out.println("Product added to cart");
	}
	public static void main (String []args)
	{
		logincode();
		searchingproduct();
		ChildClass1 c1= new ChildClass1();
		c1.addtocart();
		c1.logoutcode();
	}
}
