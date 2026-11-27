package module1;

public class ConstructorWorld 
{
	ConstructorWorld()   //This is Constructor
	{
		System.out.println("Constructor");
	}
	void areaofCircle()
	{
		 System.out.println("Non Static Method");
		
	}
    public static void main(String [] args)
   {
	
	ConstructorWorld C1=new ConstructorWorld();
	
	System.out.println("Hello");
	C1.areaofCircle();
	
	
   }
}
