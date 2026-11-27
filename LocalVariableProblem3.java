package module2;

public class LocalVariableProblem3 
{
	public static void main(String []args)
	{
		int a=100;
		a=900; //this is how we update the value of local variable
		System.out.println(a);
	}
}
