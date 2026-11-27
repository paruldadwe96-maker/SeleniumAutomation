package module1;

public class LoginToAmazon 
{
 void login(String emailid)
 {
	System.out.println(emailid);
 }
 
static void login (Long MobileNo)
 {
	 
	 System.out.println(MobileNo);
	
 }
 
 public static void main(String [] args)
 {
	 LoginToAmazon L1=new LoginToAmazon ();
	 L1.login("paruldadwe@gmail.com");
	 login(7785965428L);
 }
}
