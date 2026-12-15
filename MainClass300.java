//file handling method :
//1.createNewFile()
//2.FileWriter class (write() and close())
import java.io.*;
class MainClass300
{
	public static void main(String[]args) throws IOException
	{
			
				FileReader r=new FileReader("D:\\javacoding\\RD.txt");
			
				try
				{
					int i;
					while((i=r.read())!=-1)
					{
						System.out.print((char)i);
					}
				}
				finally
				{
					r.close();
					System.out.println("file closed");	
				}
			
	}
}
