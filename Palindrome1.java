package module2;

public class Palindrome1 
{
	public static void main(String[] args)
	 {
		 String input="mom";
		 String output="";
		 
		 for(int i=input.length()-1; i>=0; i--)
		 {
			 char c1=input.charAt(i);
			 output= output+c1;
			 
		//i=2, c1=m, output=m
		//i=1, c1=1, output=m+o=mo
		//i=0, c1=m, output=mo+m=mom
			 
		 }
		 System.out.println("This is the input:"+input);
		 System.out.println("This is the output:"+output);
		 
		 if (input.equals(output))
		 {
			 System.out.println("It is a Palindrome");
			 
		 }
		 else
		 {
			 System.out.println("It is not a Palindrome");
			 
		 }
}
}
