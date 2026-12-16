//Bubble sort algorithm
class MainClass302
{
	public static void main(String[]args)
	{
		int a[]={9,4,3,7,1,5,6,2,8};
		     
		       //4, 3, 1, 5, 6, 2, 7, 8, 9
		       //   i                 
		       //                        j 
		       //                           j+1             
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a.length-1;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;	
				}
			}
		}
		System.out.println("your sorted array is:");
		System.out.println(java.util.Arrays.toString(a));
	}
}