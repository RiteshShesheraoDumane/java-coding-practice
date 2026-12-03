class Demo
{
	int a,b;
	void display()
	{
		System.out.println("a="+a+"b="+b);
	}
}
class Mainclass268
{
    public static void main(String[]args)
    {
	Demo d1=new Demo();//with the help of reference objection 
		d1.a=10;
		d1.b=20;
		d1.display();
		new Demo().a=40;//with the help of unreference objection
		new Demo().b=26;
		new Demo().display();
	
		

	
	
    }
}