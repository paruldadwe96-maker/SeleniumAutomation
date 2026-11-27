package module2;

public class GlobalVariable5 
{
	 static int a=100;
     double b=5.10;
     
     public static void main(String []args)
     {
  	   int a=500;  //local variable
  	   System.out.println(a); //500
  	   
  	  double b=8.4;
   	 System.out.println(b);//8.4   //local variable
  	   
  	 System.out.println(GlobalVariable5.a); //global variable //100
  	   
  	 GlobalVariableUpdate g1=new GlobalVariableUpdate(); 
  	 System.out.println(g1.b); //5.10 //global variable
  	   
    	 
    	 
     }

}
