class Demo
{
	int a,b;
	Demo(int a,int b)
	{
		System.out.println("main object"+a+" "+b);
		
	}
	Demo(Demo obj)
	{
		a=obj.a;
		b=obj.b;	
	}
	void display()
	{
		System.out.println("copy of object"+a+" "+b);
	}
}
class MainClass276
{
	public static void main(String[]args)
	{
		Demo d1=new Demo(10,20);
			d1.display();
	}
}