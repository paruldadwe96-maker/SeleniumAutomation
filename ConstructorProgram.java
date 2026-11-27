package module1;

public class ConstructorProgram 
{
	ConstructorProgram()
    {
            System.out.println("1");
    }
    ConstructorProgram(int a)
    {
            System.out.println("2");
    }
    public static void main(String[] args) 
    {
            new ConstructorProgram();
            new ConstructorProgram(200);

    }
}
