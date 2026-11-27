package module2;

public class StringBuffer2
{
	public static void main (String[] args)
	 {
	   StringBuffer s1= new StringBuffer ("Java");
	   s1.append(" Course");
	   System.out.println(s1);
	   
	   s1.insert(4, " Automation ");
	   System.out.println(s1);
	   
	   s1.replace(5, 15, "Playright");
	   System.out.println(s1);
	 
	   System.out.println(s1.substring(5));
	   
	   System.out.println(s1.delete(5, 15));
	   
	   System.out.println(s1.reverse());
	   
	 }
}
