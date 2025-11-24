import java.util.Scanner;
class Larger
{
public static void main(String[] arg)
{
Scanner Sc = new Scanner(System.in);
System.out.println("Enter value of a:");
int a = Sc.nextInt();
System.out.println("Enter value of b:");
int b = Sc.nextInt();
System.out.println("Enter value of c:");
int c = Sc.nextInt();


if (a>b && a>c)
	{
System.out.println(a+  " is larger");
	}
else if (b>c)
	{

System.out.println(b +" is larger");
}
else 
	{

System.out.println(c+ " is larger");
}
}
}