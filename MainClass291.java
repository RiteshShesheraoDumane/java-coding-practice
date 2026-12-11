class MainClass291
{
	public static void main(String[]args)
	{
		int a[]={23,53,64,785,87};
		int index=-1;
		int x=64;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==x)
			{
				index=i;	
				break;
			}
		}
		System.out.println("the index is found :"+index);	
	}
}

	