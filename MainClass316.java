class MainClass316
{
	public static void main(String[]args)
	{
		//wap to find second max digit from a given numebr
		int a[]={11,15,22,19,14,17,20,12,10,22,13,22};
		   //    0, 1, 2, 3 ,4, 5, 6 ,7, 8, 9, 10
		int max=0;
		int smax=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)//11>0
			{
				smax=max;//0
				max=a[i];//11
			}
			else if(a[i]>smax && a[i]!=max)
			{
				smax=a[i];
			}
		}
		System.out.println("smax"+smax);
		System.out.println("max"+max);
		
		
	}
}

