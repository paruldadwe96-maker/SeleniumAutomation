package module1;

public class NestedIfElseProgram2 
{
public static void main(String []args)
{
	int a=10;
	int b=20;
	int c=30;
	
	if (c>a)
	{
		System.out.println ("1");
		if(b>a)
		{
		   System.out.println ("2");
		   
		}
		else
		{
		   System.out.println ("3");
		   
		}
		
	}
	else
	{
	  System.out.println ("4");	
	}
  System.out.println ("5");	
   }
}