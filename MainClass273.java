class Demo{
	int r;// instance veriable
	static String name;

	void display()
	{
		int a=80;// a is a local variable of display method 
		System.out.println(a);
		for(int i=1;i<=5;i++)
		{
			int b=76;// b is a local variable of for loop 
			System.out.println(b);
			if(i==5)d
			{
				int c=8;//  c is a local veriable of if block
				System.out.println(c);
			}
		}	
	}	
}
class MainClass273
{
	public static void main(String[] args) 
	{
        	Demo d1=new Demo();
			d1.r=23;
			System.out.println(d1.r);//23
		Demo d2=new Demo();
			d2.name="Ritesh";
			System.out.println(d2.name);//Ritesh
			d1.display();	//80
					//76
					//76
					//76
					//76
					//76
					//8		
			
    }
}

	