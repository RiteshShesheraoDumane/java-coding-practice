//class and object
//A class is a blueprint or template or virtual memory  used to create objects. 
//It contains variables and methods that define the properties and behaviour of objects.
class PersonClassAndObject_261
{
	//person's properties
	int age=23;
	int height=56;
	String color="white";
		
	//person's behavior
	void eat()
	{
		System.out.println("i am eating");
	}
	void sleep()
	{
		System.out.println("i am a sleeping");
	}
	void drink()
	{
		System.out.println("i am drinking");
	}
	public static void main(String[]args)
	{
		PersonClassAndObject_261 p = new PersonClassAndObject_261();
		System.out.println(p.age);
		System.out.println(p.height);
		System.out.println(p.color);
		
		p.eat();
		p.sleep();
		p.drink();
	}
		
}
