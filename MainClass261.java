//constructor
class Demo
{
	int a;String name;
	
	void show()
	{
		System.out.println("learn coding:"+a+" "+name);
	}
	void eat()
	{
		System.out.println("i am eating");
	}
		
}
class MainClass261
{
	public static void main(String[]args)
	{
		Demo ref =new Demo();
			ref.show();
			ref.eat();
			
	}
}