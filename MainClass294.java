//inheritance: inheritance means creating new class from existing class and new class 
//access all the properties and features from existing class so this is called as inheritance 
//through inheritance we can not access private member 
//we always create object of subclass because sub class contain all properties and features of superclass
//types of inheritance
//Hierarchical inheritance is a type of inheritance in which multiple child classes directly inherit  properties and methods from a single parent class.

class Animal
{
	void eat()
	{
		 System.out.println("Animal is eating");
	}		
}
class Dog extends Animal
{
	void bark()
	{
		 System.out.println("Dog is barking");
	}
}

class Cat extends Animal
{
	void meow()
    	{
       		 System.out.println("Cat is meowing");
    	}
	
}
class MainClass294
{
	public static void main(String[]args)
	{
		Dog d=new Dog();
		Cat c=new Cat();
			d.eat();
			d.bark();
			c.eat();
			c.meow();
				
	}
}
