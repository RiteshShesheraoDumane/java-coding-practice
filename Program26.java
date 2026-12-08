import java.util.Scanner;
class Program26
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter first number a:");
		int a=sc.nextInt();
		System.out.println("enter second number b:");
		int b=sc.nextInt();
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("The Swapped number is:"+"a="+a+"b="+b);	
	}
}