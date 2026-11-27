package module2;

public class Average 
{
  public static void main (String[] args)
  {
	  double A[]= new double[4];
	  A[0]= 10;
	  A[1]= 20;
	  A[2]= 30;
	  A[3]= 45;
	 double sum=0;
	  
	  for(int i=0; i<A.length; i++)
	  {
		  sum=sum+A[i];
	  }
	  
	  double average=sum/A.length;
	  System.out.println("Total Sum:"+sum);
	  System.out.println("Average is:"+average);
	  
	  
  }
}
