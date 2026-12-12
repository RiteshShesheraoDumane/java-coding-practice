//inheritance: inheritance means creating new class from existing class and new class 
//access all the properties and features from existing class so this is called as inheritance 
//through inheritance we can not access private member 
//we always create object of subclass because sub class contain all properties and features of superclass
//types of inheritance
//2.Multilevel inheritance:Multilevel inheritance is a type of inheritance in which one class inherits another class, and a third class inherits the second class. 
//It creates a chain of inheritance.
class GrandFather
{
	void house()
	{
		System.out.println("grandafather's house");
	}	
}
class Father extends GrandFather
{
	void car()
	{
		System.out.println("father'car ");
	}

}
class Child extends Father
{
	void bike()
	{
		System.out.println("child's bike ");
	}
}
class MainClass292
{
	public static void main(String[]args)
	{
		Child c=new Child();
			c.house();
			c.car();
			c.bike();
	}
}
