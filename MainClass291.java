//inheritance: inheritance means creating new class from existing class and new class 
//access all the properties and features from existing class so this is called as inheritance 
//through inheritance we can not access private member 
//we always create object of subclass because sub class contain all properties and features of superclass

class Parent
{
	void input()
	{
		System.out.println("this is input method of parent class");
	}	
}
class Child extends Parent
{
	void display()
	{
		System.out.println("this is display method of parent class");
	}

}
class MainClass291
{
	public static void main(String[]args)
	{
		Child c=new Child();
			c.input();
			c.display();	
	}
}
