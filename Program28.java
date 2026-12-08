import java.util.Scanner;
class Program28
{
public static void main(String[]args)
	{	
		Scanner sc=new Scanner(System.in);
		System.out.println("enter first number:");
		int a=sc.nextInt();
		System.out.println("enter last number:");
		int n=sc.nextInt();
		System.out.println("The even number is:");
		while(a<=n)
		{	
			if(a%2==1)
			{
				System.out.println(a);
			}
			a++;
		}
	} 	`		`	
}