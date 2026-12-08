import java.util.Scanner;
class Program19
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number:");
		int n=sc.nextInt();
		int lastdigit =n%10;
		System.out.println("The last digit of given number is:"+lastdigit);	
	}
}