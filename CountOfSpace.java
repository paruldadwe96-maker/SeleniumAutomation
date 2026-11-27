package module2;

public class CountOfSpace 
{
	static int countofAlpha=0;
	static int countofSpace=0;
	static int countofNumeric=0;
	static int countofSpecial=0;
	
	public static void main (String[] args)
	{
		String a="Parul Shubham Atkar 256 $#%^";
		char [] c1=a.toCharArray();
		
		for (int i=0; i<a.length();i++)
		{
			boolean b1=Character.isAlphabetic(c1[i]);
			boolean b2=Character.isWhitespace(c1[i]);
			boolean b3=Character.isDigit(c1[i]);
			countofSpecial = a.length()-(countofAlpha+countofSpace+countofNumeric);
			if(b1)
			{
				countofAlpha++;
			}
			if(b2)
			{
				countofSpace++;
			}
			if(b3)
			{
				countofNumeric++;
			}
		}
		System.out.println("Total Alphabets->"+ countofAlpha);
		System.out.println("Total Space->"+ countofSpace);
		System.out.println("Total Numeric->"+ countofNumeric);
		System.out.println("Total Special->"+ countofSpecial);
	}

}
