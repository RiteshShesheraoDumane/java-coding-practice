class Demo{
    int a;//instance veriable //a=10
	String name;

}
class MainClass271
{
	public static void main(String[] args) 
	{
        	Demo d1=new Demo();
		Demo d2=new Demo();
			d1.a=10;
			System.out.println(d1.a);

			d2.a=70;
			d2.name="Ritesh";			
			System.out.println(d2.a);
			System.out.println(d2.name);
    }
}

	