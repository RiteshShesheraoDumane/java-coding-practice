//wrp to find  second maximum element of an array
class MainClass306
{
	public static void main(String[]args)
	{
		int a[]={11,15,22,20,22};
		int max=22,smax=20;
		for(int i=0;i<a.length;i++)//i=3
		{
			if(a[i]>max)//20>22
			{
				smax=max;//15
				max=a[i];//22
			}
			else if(a[i]>smax && a[i]!=max)//20>15 && 20!=15
			{
				smax=a[i];//20
			}
		}
		System.out.println("second maximum:"+smax);
		System.out.println("maximum:"+max);
		
		
	}
}