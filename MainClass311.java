class MainClass311
{
	public static void main(String[]args)
	{
		/*
		//wap to shift character last  to first from string 
		String s1="India";
		String s2="";
		s2+=s1.charAt(s1.length()-1);//a
		for(int i=0;i<s1.length()-1;i++)
		{
			s2+=s1.charAt(i);//aIndi
		}
		System.out.println(s2);
		*/
		
		String s1="India";
			// 01234
		StringBuilder sb=new StringBuilder(s1);
		char c1=sb.charAt(0);//I
		char c2=sb.charAt(sb.length()-1);//a
		sb.setCharAt(0,c2);
		sb.setCharAt(sb.length()-1,c1);
		System.out.println(sb);
				
	}
}