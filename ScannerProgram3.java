package module1;

import java.util.Scanner;

public class ScannerProgram3 
{
	public static void main(String[] args)
	{
		Scanner s1=new Scanner(System.in);
		byte a=s1.nextByte();
		short b=s1.nextShort();
		int c=s1.nextInt();
		long d=s1.nextLong();
		
		Float e=s1.nextFloat();
		Double f=s1.nextDouble();
		boolean g=s1.nextBoolean();
		String h=s1.next();
		
		s1.close();
	}
}
