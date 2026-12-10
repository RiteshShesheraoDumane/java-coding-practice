//wap to swap first element to last element
//input: 10,20,30,40,50
//output:50,20,30,40,10

class MainClass287
{
	public static void main(String[]args)
	{
		int []a={10,20,30,40,50};
		int temp=a[0];
		a[0]=a[a.length-1];
		a[a.length-1]=temp;
		System.out.println(java.util.Arrays.toString(a));
		
	}
}

	