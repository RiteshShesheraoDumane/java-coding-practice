import java.util.Scanner;
class Bank
{
	private int bal=5000;
	private int pwd;
	public void deposite(int money)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your password");
		int pwd=sc.nextInt();
		if(pwd==123)
		{
			bal=bal+money;
			System.out.println("your deposited money is:"+money );
			System.out.println("your total balance is:"+bal);
		}
		else
		{
			System.out.println("your password is wrong");
		}
		
	}
	public void withdraw(int money)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your password");
		int pwd=sc.nextInt();
		if(pwd==123)
		{
			bal=bal-money;
			System.out.println("your withdraw money is:"+money );
			System.out.println("your total balance is:"+bal);
			System.out.println("your payment sent successfully");
		}
		else
		{
			System.out.println("your password is wrong: ");
		}		
	}
	public void checkbalance()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your password");
		int pwd=sc.nextInt();
		if(pwd==123)
		{
			System.out.println("your total balance is:"+bal);
		}
		else
		{
			System.out.println("your password is wrong");
		}
	}	
}
class Customer282
{
	public static void main(String[]args)
	{
		Bank b=new Bank();
		Scanner sc=new Scanner(System.in);
		System.out.println("1.deposite");
		System.out.println("2.withdraw");
		System.out.println("3.chickbalance");
		System.out.println("enter your choice:");
		int ch=sc.nextInt();
		switch(ch)
		{
			case 1:
				System.out.println("enter deposited money:");
				int d=sc.nextInt();
				b.deposite(d);
				break;
			case 2:
				System.out.println("enter deposited money:");
				int k=sc.nextInt();
				b.withdraw(k);
				break;
			case 3:
				b.checkbalance();
				break;
			default:
				System.out.print("invalid choice");
		}
	}
}
