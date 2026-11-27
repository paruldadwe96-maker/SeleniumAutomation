package module2;
abstract class AB1
{
  abstract void method1();    //50% abstraction
  abstract void method2();    //50% abstraction
  
 static void method3()
 {
	 System.out.println("Concrete class 1");  //50% abstraction
		
 }
 
 static void method4()
 {
	 System.out.println("Concrete class 2");  //50% abstraction
		
 }
}

public class CC1 extends AB1
{

public static void main (String [] args)
{
	
}
	void method1() 
	{
		System.out.println("Developer can write the real logic here 1");
		
	}


	void method2() 
	{
		
		System.out.println("Developer can write the real logic here 2");
	}

}
