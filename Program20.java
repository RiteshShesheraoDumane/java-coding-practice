import java.util.Scanner;
class Program20
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number:");
		int n=sc.nextInt();
		int lastdigit =n%10;
		int secondlastdigit = (n/10)%10;
		int thirdlastdigit =(n/100)%10;
		int fourthlastdigit =(n/1000)%10;
		System.out.println("The lastdigit digit of given number is:"+lastdigit );
		System.out.println("The secondlastdigit digit of given number is:"+secondlastdigit );
		System.out.println("The thirdlastdigit digit of given number is:"+thirdlastdigit );
		System.out.println("The forthlastdigit digit of given number is:"+fourthlastdigit );				
	}
}