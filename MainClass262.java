//what is constructor 
//def:constructor is a special type of method whose name is same as a class name is called as a constructor
// the main perpose of constructor is initialize the object 
// every java class has a constructor
// constructor is automatically called at the time of object creation
// constructor never contain any return type including void 
// 1> default constructor
Def: a constructor which does not have any parameter is called as default constructor
class Demo
{
	int a;String name;boolean b;//instance variable(non static variable) of a class
	Demo()
	{
		a=1000;name="shubham";b=true;
	}
	void show()
	{
		System.out.println("learn coding:"+a+" "+name+" "+b);
	}
	
		
}
class MainClass262
{
	public static void main(String[]args)
	{
		Demo ref=new Demo();
			ref.show();
			
	}
}