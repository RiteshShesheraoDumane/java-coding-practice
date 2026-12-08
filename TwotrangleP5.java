class TwotrangleP5
{
public static void main(String[]args)
{
int n=5;
for(int i=1;i<=(n*2)-1;i++)
{
 if(i<=n)
 {
  for(int j=i;j<=n;j++)
  {
   System.out.print(n-i+1);
  }

 }
 else
 {
   for(int j=i;j>=n;j--) //i=6 6>=5 
   {
    System.out.print(i-n+1); //6
   }
 }
System.out.println();
}
}
}