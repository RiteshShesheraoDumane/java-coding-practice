//wap to shift last element to first element without using third variable
//input: 11,15,22,19,14,17,12,10,13
//output:22

class MainClass290
{
	public static void main(String[]args)
	{
		int []a={11,15,22,19,14,17,12,10,13};
			
			int max=a[0];
			for(int i=1;i<a.length;i++)
			{
				if(a[i]>max)
				{
					max=a[i];
				}
			}
			System.out.println(max);
			
	}
}

	