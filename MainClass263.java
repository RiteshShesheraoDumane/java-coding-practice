//what is constructor 
//def:constructor is a special type of method whose name is same as a class name is called as a constructor
// the main perpose of constructor is initialize the object 
// every java class has a constructor
// constructor is automatically called at the time of object creation
// constructor never contain any return type including void 
// 1> Parameterized constructor
//Def: a constructor through which we can pass one or more parameter  is called as parameterized constructor
class Demo
{
	int x;int y;
	Demo(int a,int b)//parameterized constructor
	{
		x=a;y=b;
	}
	void show()
	{
		System.out.println("learn coding:"+x+" "+y);
	}
	void display(int r,String name)
	{
		System.out.println("learn coding:"+r+" "+name);
	}
	
		
}
class MainClass263
{
	public static void main(String[]args)
	{
		Demo ref=new Demo(100,500);
			ref.show();
			ref.display(23,"ritesh");
			
	}
}