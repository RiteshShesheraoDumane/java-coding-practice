//interface in java: interface is just like a class it contain only abstract method and not contain 
//non abstract method it is called as interface 
//interface's veriable always by default public+static and final similarly method are bydefault public and abstract
//but now according to the jdk 1.8 interface have two new method the first is default and second is static
//we dont create object for interface we create like absract class we  create object for child class and access to the interface method and veriable

interface Vehical
{
	String name="TVS";//public + static + final
	
	void start();//public + abstract
	void stop();//public + abstract
	
	default void color()
	{
		System.out.println("TVS color is red");
	}
	 static void speed()
	{
		System.out.println("TVS speed is 100km/hr");
	}
	
} 
class Customer implements Vehical
{
	
	@Override
	public void start()
	{
		System.out.println("key is insert and switch on"+name);
	}
	
	@Override
	public void stop()
	{
		System.out.println("key is inserted and switch off"+name);
	}
} 
class MainClass283
{
	public static void main(String[]args)
	{
		Customer c=new Customer();
			c.start();
			c.stop();		
			c.color();
			Vehical.speed();
			System.out.println(Vehical.name);
			
	}
}