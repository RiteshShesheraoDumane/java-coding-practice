class Demo{
   static  int a;//instance veriable //a=10
	

}
class MainClass272
{
	public static void main(String[] args) 
	{
        	Demo d1=new Demo();
		Demo d2=new Demo();
			d1.a=100;
			System.out.println(d1.a);
			System.out.println(d2.a);
			System.out.println(Demo.a);
			
    }
}

	