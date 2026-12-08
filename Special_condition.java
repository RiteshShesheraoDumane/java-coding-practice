class Special_condition
{
public static void main(String[]args)
{
int a=20,b=30,c=10,d=100,e=10;
String ans=(a>b && a>c && a>d && a>e)?"a is greater":(b>a && b>c && b>d && b>e)?"b is greater":(c>a && c>b && c>d &&c>e)?" c is greater":(d>a && d>b && d>c&& d>e)?"d is greater":(e>a && e>b && e>c && e>d)?"e is greater":"failed";
System.out.println(ans);


}
}