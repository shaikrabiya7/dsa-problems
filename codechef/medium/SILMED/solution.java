import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	 Scanner sc=new Scanner(System.in);
	 int a=sc.nextInt();
	 int b=sc.nextInt();
	 int c=sc.nextInt();
	 
	 int max=0;
	 int max1=0;
	 System.out.println((a + b + c) - Math.max(a, Math.max(b, c)) - Math.min(a, Math.min(b, c)));

	}
}
