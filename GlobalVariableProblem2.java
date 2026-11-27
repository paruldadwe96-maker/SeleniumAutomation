package module2;

public class GlobalVariableProblem2 
{
   static int a=100; //global variable
   double b=1.24;   //instance variable 
   
   static void add()
   {
	   int z=100; //local variable
   }
   
   public static void main(String []args)
   {
	   String name="Soniya";  //local variable
   }
}
