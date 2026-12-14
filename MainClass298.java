class Demo
{	
	static boolean binarySearch(int arr[],int target)
	{
		int n=arr.length;
		int start=0,end=n-1;
		while(start<=end)
		{
			int mid=(start+end)/2;
			if(target==arr[mid])
			{
				return true;
			}
			else if(target<arr[mid])
			{
				end=mid-1;
			}
			else//target>arr[mid]
			{
				start=mid+1;
			}	
		}
		return false;
	}
}
class MainClass298
{

	public static void main(String[]args)
	{
		int arr[]={1,2,3,4,5};
		int target=10;
		System.out.println(Demo.binarySearch(arr,target));	
	}
}