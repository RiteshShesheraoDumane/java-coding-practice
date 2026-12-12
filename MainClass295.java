//polymorphism: polymorphism is a concept of oops and its a greak word whose meaning is same but different type of parameter is called as polymorphism
//Types of Polymorphism 
//1.Compile-time polymorphism:"When multiple methods have the same name but different parameters, and the compiler decides which method to call at compile time, it is called compile-time polymorphism."
//Remember this:
//- Same method name = add()
//- Different parameters = 2 arguments or 3 arguments.
//- Compiler decides which method to call.
//- This is called Compile-time Polymorphism (Method Overloading).
class Person
{
	void add()
	{
		int a=10, b=20;
		int c=a+b;
		System.out.println(c);
	}
	void add(int x)
	{
		System.out.println(x);
	}
	void add(int a,int b)
	{
		int r=a+b;
		System.out.println(r);
	}
	void add(int x,double y)
	{
		double c=x+y;
		System.out.println(c);
	}	
	
}
class MainClass295
{
	public static void main(String[]args)
	{
		Person p=new Person();
			p.add();
			p.add(25);
			p.add(76,97);
			p.add(45,12.30);
	}
}
