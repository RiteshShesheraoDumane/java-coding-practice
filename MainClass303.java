class MainClass303
{
	public static void main(String[]args)
	{
		int a[]={10,20,30,40,50};
		      // 50 20 30 40 10

		// goal: 50 40 30 20 10
		for(int i=0;i<a.length/2;i++)
		{
			a[i]=a[i]+a[a.length-1-i];//10+50=60
			a[a.length-1-i]=a[i]-a[a.length-1-i];//60-50=10
			a[i]=a[i]-a[a.length-1-i];//60-10=50	
		}
		System.out.println(java.util.Arrays.toString(a));
		
		
	}
}