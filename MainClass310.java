class MainClass310
{
	public static void main(String[]args)
	{
		//String s1=new String("INDIA");//by using new keyword
		//String s1="INDIA";// by using literal way
		//System.out.println(new String("INDIA"));// by using anonymous way	
		//System.out.println("INDIA");

		//char c="INDIA".charAt(2);
		//System.out.println(c);
			
		//char c[]={'I','N','D','I','A','A'};
		//System.out.println(c);
		
		//String s2=new String(c);
		//System.out.println(c);
		

		/*
		StringBuffer sb=new StringBuffer("India");
		sb.append("Digital");
		System.out.println(sb);
		
		StringBuilder sb1=new StringBuilder("Digital");
		sb1.append("India");
		System.out.println(sb1);
		*/
	



		

		/*
		String s1="India";
		StringBuilder sb=new StringBuilder();
		sb.append(s1.substring(1));
		sb.append(s1.charAt(0));
		System.out.println(sb);

		*/
		/*
		String s1="India";
		StringBuilder sb=new StringBuilder();
		sb.append(s1.charAt(0));//India
		sb.deleteCharAt(0);
		System.out.println(sb);
		*/
		
		



		
		/*
		method 1

		wap to shift first character to last
		String s1="India";
		String s2="";
		for(int i=1;i<s1.length();i++)
		{
			s2+=s1.charAt(i);
		}
		s2+=s1.charAt(0);
		System.out.println(s2);
		*/
		
		/*
		method 2
		String s1="India";
		StringBuffer sb=new StringBuffer();
		for(int i=1;i<s1.length();i++)
		{
			sb.append(s1.charAt(i));//ndia
		}
		sb.append(s1.charAt(0));//ndiaI
		System.out.println(sb);
		*/

		/*
		String s1="Harry";
		String name=s1.toUpperCase();//HARRY
		String name2=s1.toLowerCase();//harry
		System.out.println(name);
		System.out.println(name2);
		System.out.println(s1.length());//5
		*/

		//String s1="Harry";
		//System.out.println(s1.substring(0,4));//Harr
		//System.out.println(s1.startsWith("Harr"));//true
		//System.out.println(s1.endsWith("rry"));//true
		//System.out.println(s1.charAt(1));
		
		
		
		
	}
}

