//what is constructor 
//def:constructor is a special type of method whose name is same as a class name is called as a constructor
// the main perpose of constructor is initialize the object 
// every java class has a constructor
// constructor is automatically called at the time of object creation
// constructor never contain any return type including void 
// 3> Copy constructor
//Def:whenever we pass object reference to the constructor then it is called as copy constructor

class Demo
{
	int a;String name;
	Demo()
	{
		a=10;name="shubham";
		System.out.println(a+" "+name);
	}
	Demo(Demo ref)
	{
		a=ref.a;
		name=ref.name;
		System.out.println(a+" "+name);	
	}
	
		
}
class MainClass264
{
	public static void main(String[]args)
	{
		Demo r1=new Demo();
		Demo r2=new Demo(r1);
		
			
	}
}