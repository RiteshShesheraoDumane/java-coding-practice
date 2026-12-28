class MainClass313
{
	public static void main(String[]args)
	{
	//	WAP to shift the maximum element at the first position in an array.
		int a[] = {11,15,22,19,14,17,12,10,13};
			// 0, 1, 2 , 3, 4, 5 ,6, 7, 8
			//    i  i+1
			int index=0;//2
			for(int i=1;i<a.length;i++)
			{
				if(a[i]>a[index])
				{
					index=i;//2
				}
			}
			for(int i=index-1;i>=0;i--)//i=2-1=1
			{
				int temp=a[i];//
				a[i]=a[i+1];
				a[i+1]=temp;
			}
			System.out.println(java.util.Arrays.toString(a));
		
		
		
		
	}
}