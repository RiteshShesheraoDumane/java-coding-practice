class Demo
{
    	int a,b;
	void display()
	{
		System.out.println("a="+a+"b="+b);//
	}
	public boolean equals(Object obj)
	{
		Demo d2=(Demo)obj;
		if(a==d2.a)
			if(b==d2.b)
				return true;
		return false;
	}
	
	  
}

class MainClass266
{
    public static void main(String[]args)
    {
        Demo d1=new Demo();
	System.out.println(d1.hashCode());//
	Demo d2=new Demo();
	System.out.println(d2.hashCode());
	d1.display();
	d2.display();
	System.out.println(d1==d2);
	System.out.println(d1.equals(d2));
	

	
	

    }
}