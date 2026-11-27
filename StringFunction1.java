package module2;

public class StringFunction1 
{
   public static void main(String []args)
   {
	   //trim()
	   String a="This is Automation Batch 72";
	   
	   String z=new String ("This is Automation Batch 72");
	   boolean z1=a.equals(z);
	   System.out.println(z1);
	   
	   System.out.println("This is the input->"+a);
	   
	   System.out.println("This is the output->");
	   System.out.println(a.trim());
	   String c=a.trim();
	   System.out.println(c);
	  
	   //length()
	   String b="Hello";
	   System.out.println(b.length());
	   int count= b.length();
	   System.out.println(count);
	   
	   //charAt
	   char c1=c.charAt(5);
	   System.out.println(c1);
	   
	   //replace
	   String d=c.replace("Automation","Java");
	   System.out.println(d);
	   
	   //replaceAll
	   String e="ABC789 hgjfd788AVBSDV";
	   System.out.println(e.replaceAll("[A-Z]", "*"));   
	   System.out.println(e.replaceAll("[a-z]", "-"));
	   System.out.println(e.replaceAll("[1-9]", "&"));

	   //UpperCase
	   String f=b.toUpperCase();
	   System.out.println(f);
	   
	   //Concat
	   String g= b.concat(" Students");
	   System.out.println(g);
	   
	 
	   
	  
   }
}
