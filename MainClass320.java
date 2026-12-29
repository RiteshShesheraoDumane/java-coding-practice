class MainClass320
{
	public static void main(String[]args)
	{
		//input: International
		//output:6nt5rn4t32n1l
		
		String s1="International";
		int count=0;
		StringBuilder sb=new StringBuilder(s1);
		for(int i=sb.length()-1;i>=0;i--)
		{
			char c=sb.charAt(i);//a
			if(c=='A'||c=='a'||c=='E'||c=='e'||c=='I'||c=='i'||c=='O'||c=='o'||c=='U'||c=='u')
			{
				sb.deleteCharAt(i);//a
				sb.insert(i,++count);
			}
		}
		System.out.println(sb);
		
	}
}