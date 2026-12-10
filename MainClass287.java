//wap ro shift first element to last from array
//input: 10,20,30,40,50
//output:20,30,40,50,10

class MainClass287
{
	public static void main(String[]args)
	{
		int []a={10,20,30,40,50};
		int temp=a[0];
		for(int i=1;i<a.length;i++)
		{
			a[i-1]=a[i];
		}
		a[a.length-1]=temp;
		System.out.println(java.util.Arrays.toString(a));
	}
}

