//polymorphism: polymorphism is a concept of oops and its a greak word whose meaning is same but different type of parameter is called as polymorphism
//Types of Polymorphism 
//1.Runtime polymorphism:"When a child class provides its own implementation of a method that is already defined in the parent class with the same method name and parameters, it is called method overriding. The method call is resolved at runtime by the JVM. This is called runtime polymorphism."
//Remember this:
//- Same method name = display()
//- Same parameters = Same method signature.
//- Inheritance is required.
//- Child class provides its own implementation.
//- JVM decides which method to execute at runtime.
//- This is called Runtime Polymorphism (Method Overriding).

class Person
{
	void display( )
	{
		System.out.println("Parent class method");
	}	
	
}
class Child extends Person
{
	@Override
	void display( )
	{
		super.display();
		System.out.println("child class method");
	}
}
class MainClass296
{
	public static void main(String[]args)
	{
		Child c=new Child();
			c.display();
			
	}
}
