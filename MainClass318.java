class MainClass318
{
	public static void main(String[]args)
	{
		/*
		//method 1
		//wap to count vowels from string
		String s1="International";
		int count=0;
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)=='A'||s1.charAt(i)=='a'||
			s1.charAt(i)=='E'||s1.charAt(i)=='e'||
			s1.charAt(i)=='I'||s1.charAt(i)=='i'||
			s1.charAt(i)=='O'||s1.charAt(i)=='o'||
			s1.charAt(i)=='U'||s1.charAt(i)=='u')
			count++;
		}
		System.out.println(count);
		*/
		
		/*
		//method 2
		String s1="International";
		int count=0;
		for(int i=0;i<s1.length();i++)
		{
			char c=s1.charAt(i);
			if(c=='A'||c=='a'||c=='E'||c=='e'||c=='I'||c=='i'||c=='O'||c=='o'||c=='U'||c=='u')
			{
				count++;
			}
			
		}
		System.out.println(count);
		*/

		/*
		//method 3
		String s1="International";
		String s2=s1.toUpperCase();
		int count=0;
		for(int i=0;i<s2.length();i++)
		{
			char c=s2.charAt(i);
			if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
			{
				count++;
			}
		}
		System.out.println(count);
		*/
		
		/*
		//method 4
		String s1="International";
		String s2="AEIOUaeiou";
		int count=0;
		for(int i=0;i<s1.length();i++)
		{
			if(s2.contains(String.valueof(s1.charAt(i))))
			{
				count++;
			}
		}
		System.out.println(count);
		*/
		
		//method 5
		String s1="International";
		String s2=s1.replaceAll("(?i)[^aeiou]","");
		System.out.println(s2.length());
		
	}
}