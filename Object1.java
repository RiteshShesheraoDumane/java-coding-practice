class Demo{
void m1(){
System.out.println("Hello ritesh");
}
}

class Object1{
public static void main(String ar[]){
Demo d1=new Demo();
System.out.println(d1);
System.out.println(d1.hashCode());
System.out.println(d1.getClass());
System.out.println(d1.getClass().getName());
}
}