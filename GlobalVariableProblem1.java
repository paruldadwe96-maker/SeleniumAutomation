package module2;

public class GlobalVariableProblem1 
{
      static int a=10; //global variable
      static int b=2;	//global variable
      
       public static void add()
      {
    	  int c=a+b; //local variable
    	  System.out.println(c);
      }
      
      public static void sub()
      {
    	  int c=a-b;
    	  System.out.println(c);
      }
      
      public static void mul()
      {
    	  int c=a*b;
    	  System.out.println(c);
      }
      
      public static void div()
      {
    	  int c=a/b;
    	  System.out.println(c);
      }
      public static void main(String []args)
  	{
    	  add();
    	  sub();
    	  mul();
    	  div();
  	}
      
      
      
      
}

