//wrp to reverse an array by using two pointers
class MainClass304
{
	public static void main(String[]args)
	{
		int a[]={10,20,30,40,50};
		 //       0  1  2  3   4	
		       //       i 
	//			j
	
		// goal: 50 40 30 20 10
		int i=0,j=a.length-1;
		
		while(i<j)//2<2
		{
			int temp=a[i];//20
			a[i]=a[j];
			a[j]=temp;
			i++;
			j--;	
		}
		System.out.print(java.util.Arrays.toString(a));
		
		
		
	}
}