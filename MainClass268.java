class Demo
{
    	int a,b;
	static int c;
	Demo()
	{
		System.out.println("default constructor");
	}
	
	void display()
	{
		System.out.println("a="+a+"b="+b+"c="+c);
	}
	  
	{//instance block
		a=10;
		b=20;
		System.out.println("instance block called");
	}
	static{//static block called
		c=100;
		System.out.println("static block called");
	}
}

class MainClass268
{
    public static void main(String[]args)
    {
	Demo d1=new Demo();
	Demo d2=new Demo();
	d1.display();
	d2.display();

	
	
    }
}