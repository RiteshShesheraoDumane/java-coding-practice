//wap to shift first element to last element without using third variable
//input: 10,20,30,40,50
//output:20,30,40,50,10

class MainClass289
{
	public static void main(String[]args)
	{
		int []a={10,20,30,40,50};
			
			//20,30,40,50,10
			for(int i=0;i<a.length-1;i++)
			{
				a[i]=a[i]+a[i+1];//10+20=30
				a[i+1]=a[i]-a[i+1];//30-20=10
				a[i]-=a[i]-a[i+1];	
			}
			System.out.println(java.util.Arrays.toString(a));	
	
	}
}

	