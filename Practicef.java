class Practicef
{
	public static void main(String []args )
	{
		int a=50,b=40,c=30,d=60;
		if(a>b)
		{
			if(a>c)
			{
				if(a>d)
				{
					System.out.print("a is greater");
				}
				else
				{
					System.out.print("d is greater");
				}
			}
			else
			{
				if(c>d)
				{
					System.out.print("c is greater");
				}
				else
				{
					System.out.print("d is greater");
				}
			}
						
		}
		else
		{
			if(b>c)
			{
				if(b>d)
				{
					System.out.print("b is greater ");
				}
				else
				{
					System.out.print("d is greater");
				}
			}
			else
			{
				if(c>d)
				{
					System.out.print(" c is greater");
				}
				else
				{
					System.out.print("d is greaster ");
				}
			}
		}

		
	}
}