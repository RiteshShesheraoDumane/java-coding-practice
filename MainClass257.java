// find the unique number in a given array where all the elements are being repeated twise with one value being unique
import java.util.Scanner;
class Demo
{
	static int findunique(int []arr)
	{
		int n=arr.length;
		for(int i=0;i<=n;i++)
		{
			for(int j=i+1;j<n;j++)
			{
				if(arr[i]==arr[j])
				{
					arr[i]=-1;
					arr[j]=-1;
				}
			}
		}
		int ans=-1;
		for(int i=0;i<n;i++)
		{
			if(arr[i]>0)
			{
				ans=arr[i];
			}
		}
		return ans;	
	}
}
class MainClass257
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size:");
		int n=sc.nextInt();	

		int [] arr=new int[n];
		System.out.println("enter array element:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("unique number is:"+Demo.findunique(arr));
		
		
		
	}
}