//what is constructor 
//def:constructor is a special type of method whose name is same as a class name is called as a constructor
// the main perpose of constructor is initialize the object 
// every java class has a constructor
// constructor is automatically called at the time of object creation
// constructor never contain any return type including void 
// 3> private constructor
/*
syntax
class A
{    
	private A( )
	{
	
        }
}
*/
//Def:in java it is possible to write a constructor as a private but according to the rule we cant access private members outside is called as copy constructor

class MainClass265
{
	int a;String name;boolean b;
	private MainClass265()
	{
		a=200; name="akash";b=false;
		System.out.println(a+" "+name+" "+b);	
	}

	public static void main(String[]args)
	{
		MainClass265 ref=new MainClass265();			
	}
	
}

