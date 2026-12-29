class MainClass321
{
	public static void main(String[]args)
	{
		//reverse given string 
		//input: Bharat
		//output: tarahB
	
		/*
		method 1
		String s1="Bharat";
		StringBuilder sb=new StringBuilder(s1);//Bharat
		String s2=sb.reverse().toString();//tarahB
		System.out.println(s2);
		*/
		
		
		//method 2
		String s1="Bharat";
		//         i
		//	        j
		StringBuilder sb=new StringBuilder(s1);
		int i=0;int j=sb.length()-1;
		while(i<j)
		{
			char a=sb.charAt(i);
			char b=sb.charAt(j);
			char temp=a;
			a=b;
			b=temp;
			sb.setCharAt(i,a);
			sb.setCharAt(j,b);
			i++;j--;	
		}
		System.out.println(sb);
		
	}
}