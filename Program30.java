import java.util.Scanner;
class Program30
{
	public static void main(String[]args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number:");
	int n=sc.nextInt();
	int numberofdigit=0;
	while(n>0)
	{
		numberofdigit++;
		n=n/10;
		
	}
	System.out.println("the number of digit is "+numberofdigit);
	}
}