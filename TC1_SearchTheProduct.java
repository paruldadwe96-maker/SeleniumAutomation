package module2;

public class TC1_SearchTheProduct extends AmazonLogin
{
	static void SearchTheProduct()
	{
		System.out.println("Search The Product");
		
	}
	
	public static void main(String []args)
	{
		login();
		SearchTheProduct();
		logout();
	}
}
