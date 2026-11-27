package module1;

public class AreaOfCircleMethodOverloding 
{
	static void areaofcircle(int radius)
	{
		double pi=3.14;//local variable
		double area=pi*radius*radius;
		System.out.println(area);
	}
	static void areaofcircle(double radius)
	{
		double pi=3.14;//local variable
		double area=pi*radius*radius;
		System.out.println(area);
	}
	public static void main(String[] args) 
    {
		areaofcircle(12);
		areaofcircle(5.5);
    }
}



