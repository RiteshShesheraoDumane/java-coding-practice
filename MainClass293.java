//inheritance: inheritance means creating new class from existing class and new class 
//access all the properties and features from existing class so this is called as inheritance 
//through inheritance we can not access private member 
//we always create object of subclass because sub class contain all properties and features of superclass
//types of inheritance
//Multiple inheritance is a type of inheritance in which a single child class inherits properties and features from more than one parent class.

//Important: Java does not support multiple inheritance through classes, but it supports multiple inheritance through interfaces.
//It creates a chain of inheritance.

interface Father
{
	void car();//public+abstract		
}
interface Mother 
{
	void house();//public+abstract
}

class Son implements Father,Mother
{
	public void car()
	{
		System.out.println("Father's car");
	}
	public void house()
	{
		System.out.println("Mother's house");
	}
	
}
class MainClass293
{
	public static void main(String[]args)
	{
		Son s=new Son();
			s.car();
			s.house();		
	}
}
