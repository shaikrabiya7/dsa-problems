import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
		    int n=sc.nextInt();
		    String s=sc.next();
		    int i;
		    for( i=0;i<s.length()-1;i++) {
		        if(s.charAt(i)>s.charAt(i+1)) {
		            break;
		        }
		    }
		  //  int res=;
		  //  int res2=;
		    System.out.println(s.substring(0,i)+s.substring(i+1));
		}

	}
}
