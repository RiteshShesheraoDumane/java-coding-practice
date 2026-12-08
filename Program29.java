import java.util.Scanner;
class Program29
{
public static void main(String[]args)
	{	
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number for printing table:");
		int n=sc.nextInt();
		for(int i=n;i>=1;i--)
		{
			if(i<=10)
			{
				System.out.println(n+"x"+i+"="+n*i);
			}
		}
	} 				
}