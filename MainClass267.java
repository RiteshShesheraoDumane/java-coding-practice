class Demo
{
    	int a,b;
	Demo()
	{
		System.out.println("default constructor");
	}
	Demo(int a,int b)
	{
		this.a=a;
		this.b=b;
		System.out.println("user-defined constructor");
	}
	void display()
	{
		System.out.println("a="+a+"b="+b);
	}
	  
}

class MainClass267
{
    public static void main(String[]args)
    {
	Demo d1=new Demo();
	Demo d2=new Demo(40,50);
	Demo d3=new Demo(60,70);
	d1.display();
	d2.display();
	d3.display();
    }
}