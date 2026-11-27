package module2;

public class Reverse1
{
 public static void main(String[] args)
 {
	 String input= "Automation Testing";
	 String output= "";
	
	 
	for(int i=input.length()-1; i>=0; i--)
	{
		char c1= input.charAt(i);
		output= output+c1;
		
	}
	System.out.println("This is the input:"+ input);
	System.out.println("This is the output:"+ output);
 }
}
