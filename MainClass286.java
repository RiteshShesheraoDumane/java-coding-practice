import java.util.Scanner;
class Calculator
{
	void addition(int a,int b)
	{
		int c=a+b;
		System.out.println("your addition is:"+c);
	}
	void substraction(int a,int b)
	{
		int c=a-b;
		System.out.println("your substraction is:"+c);
	}
	void multiplication(int a,int b)
	{
		int c=a*b;
		System.out.println("your multiplication is:"+c);
	}
	void division(int a,int b)
	{
		int c=a/b;
		System.out.println("your division is:"+c);
	}
		
}
class MainClass286
{

	public static void main(String[]args)
	{
		Calculator c=new Calculator();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter first number");
		int n1=sc.nextInt();
		System.out.println("enter second number");
		int n2=sc.nextInt();
		
		System.out.println("enter your choice which operation you want to perform:");
		System.out.println("1.addition");
		System.out.println("2.substraction");
		System.out.println("3.multiplication");
		System.out.println("4.division");	
		
		int ch=sc.nextInt();
		switch(ch)
		{
			case 1:
				c.addition(n1,n2);
				break;
			case 2:
				c.substraction(n1,n2);
				break;
			case 3:
				c.multiplication(n1,n2);
				break;
			case 4:
				c.division(n1,n2);
				break;
			default:
				System.out.println("invalid choice");
				
				
		}		
	}
}
