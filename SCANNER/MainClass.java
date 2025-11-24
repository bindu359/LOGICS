import java.util.Scanner;
class MainClass
{
public static void main(String[] arg)
{
Scanner Sc = new Scanner(System.in);
System.out.println("Enter the Number:");
int a = Sc.nextInt();
if (a>0)
	{
System.out.println( "the number is positive");
	}
else
	{

System.out.println("the number is negative");
}
}
}