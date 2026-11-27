package module2;

public class CountOfAlphabets 
{
	static int countofalpha=0;
	
	public static void main (String[] args)
	{
		String a="Parul Shubham Atkar";
		char [] c1=a.toCharArray();
		
		for (int i=0; i<a.length();i++)
		{
			boolean b1=Character.isAlphabetic(c1[i]);
			if(b1)
			{
				countofalpha++;
			}
		}
		System.out.println("Total Alphabets->"+ countofalpha);
	}

}
