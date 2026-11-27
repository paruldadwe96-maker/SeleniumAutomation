package module2;

public class GlobalVariableUpdate 
{
     static int a=100;
     double b=5.10;
     
     public static void main(String []args)
     {
  	   a=500;
  	   System.out.println(a);
  	   
  	 GlobalVariableUpdate g1=new GlobalVariableUpdate();
  	 System.out.println(g1.b=8.156);
  	   
    	 
    	 
     }
	
	
	
	
}
