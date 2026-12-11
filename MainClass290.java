//wap to shift last element to first element without using third variable
//input: 10,20,30,40,50
//output:50,10,20,30,40

class MainClass290
{
	public static void main(String[]args)
	{
		int []a={10,20,30,40,50};
			
			//50,10,20,30,40
			for(int i=a.length-2;i>=0;i--)
			{
				a[i]=a[i]+a[i+1];//10+20=30
				a[i+1]=a[i]-a[i+1];//30-20=10
				a[i]=a[i]-a[i+1];//30-10=20
				
			}
			System.out.println(java.util.Arrays.toString(a));	
	
	}
}

	