class MainClass312
{
	public static void main(String[]args)
	{
		 int a[]={10,20,30,40,50};
		//   50,40,30,20,10
		//   i          
		//                j
		int i=0;int j=a.length-1;
		while(i<j)
		{
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			i++;
			j--;
		}
		System.out.println(java.util.Arrays.toString(a));
	}
}