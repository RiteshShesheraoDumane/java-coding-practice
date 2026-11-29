import java.util.Scanner;
class Demo
{
	static int firstRepeatingNumber(int []arr)
	{
		int n=arr.length;
		for(int i=0;i<n;i++)//first number
		{
			for(int j=i+1;j<n;j++)//second number
			{
				if(arr[i]==arr[j])//found answer
				{
					return arr[i];
				}
			}
		}
		return -1;
	}
}
class MainClass259
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array:");
		int n=sc.nextInt();
		
		int []arr=new int[n];
		System.out.println("enter array elements:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("find first repeated value:"+Demo.firstRepeatingNumber(arr));
	}
}