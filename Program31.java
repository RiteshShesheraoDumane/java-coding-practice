import java.util.Scanner;
class Program31
{
	public static void main(String[]args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number:");
	int n=sc.nextInt();
	int sumofdigit=0;
	while(n>0)
	{
		sumofdigit=sumofdigit+n%10;
		n=n/10;
	}	
	System.out.println("the sum of digit is:"+sumofdigit);
	}
}