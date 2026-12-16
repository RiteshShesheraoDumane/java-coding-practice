class MainClass301
{
	public static void main(String[]args)
	{
		int a[]={9,4,3,7,1,5,6,2,8};
		     
		       //9,4,3,7,1,5,6,2,8
		       //i 
		       //  j
		for(int i=0;i<a.length-1;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j])
				{
					int temp =a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("your sorted array is");
		System.out.println(java.util.Arrays.toString(a));
	}
}