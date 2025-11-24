import java.util.Scanner;
class MainClass1
{
public static void main(String[] arg)
{
Scanner Sc = new Scanner(System.in);
System.out.println("Enter the number:");
int a = Sc.nextInt();
if (a%2==0)
	{
System.out.println( "the number is even");
	}
else
	{

System.out.println("the number is odd");
}
}
}