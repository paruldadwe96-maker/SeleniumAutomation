package module2;

public class StringBuffer1 
{
 public static void main (String[] args)
 {
   StringBuffer s1= new StringBuffer ("college");//length is 7 and initial capacity is 16
   System.out.println(s1.length());
  
   s1.append(" name is RGCER");
   System.out.println(s1);
 
   
   StringBuffer s2= new StringBuffer (" "); 
   s2.append("2nd constructor");
   System.out.println(s2);
   
   
   StringBuffer s3= new StringBuffer (50); 
   s3.append("3rd constructor");
   System.out.println(s3);
   
   
   
 }
}
