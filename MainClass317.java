class MainClass317
{
	public static void main(String[]args)
	{
		// wap to seperate odd and even element from array here i am solving problem by pointer 8:37
		int a[]={16,15,22,19,14,17,20,12,10,13};
		//             i
		//				  j
		int i=0;int j=a.length-1;
		while(i<j)//
		{
			if(a[i]%2==0 && a[j]%2!=0)
			{
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
				i++;j--;
			}
			else if(a[i]%2!=0)
			{
				i++;
			}
			else if(a[j]%2==0)
			{
				j--;
			}
		}
		System.out.println(java.util.Arrays.toString(a));	
	}
}

