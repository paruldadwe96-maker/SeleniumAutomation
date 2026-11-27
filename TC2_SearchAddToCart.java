package module2;

public class TC2_SearchAddToCart extends  AmazonLogin 
{

	static void SearchAddToCart()
	{
		System.out.println("Searching and Adding To Cart ");
		
	}
	
	public static void main(String []args)
	{
		login();
		SearchAddToCart();
		logout();
	}
	
	
}
