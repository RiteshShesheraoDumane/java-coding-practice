class MainClass284
{
	public static void main(String[]args)
	{
		int a[]={18,15,13,10,12,7,11,19,21,16,22,20};
		int oddsum=0,evensum=0,oddcount=0,evencount=0;
		for(int i= 0;i<a.length;i++)
		{
			int element=a[i];
			if(element%2!=0)
			{
				oddsum+=element;
				oddcount++;
			}
			else
			{
				evensum+=element;
				evencount++;
			}
			
		}
		double avg=oddsum/(double)oddcount;
		System.out.println("the sum of odd"+avg);
		double avg1=evensum/(double)evencount;
		System.out.println("the sum of even"+avg1);
		
				
	}
}