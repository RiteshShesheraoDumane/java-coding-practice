//wap to swap first element to last element without using third variable
//input: 10,20,30,40,50
//output:50,20,30,40,10

class MainClass288
{
	public static void main(String[]args)
	{
		int []a={10,20,30,40,50};
			//60,20,30,40,10
		a[0]=a[0]+a[a.length-1];//10+50=60
		a[a.length-1]=a[0]-a[a.length-1];//60-50=10
		a[0]=a[0]-a[a.length-1];//60-10=50
		System.out.println(java.util.Arrays.toString(a));
		
	}
}

	