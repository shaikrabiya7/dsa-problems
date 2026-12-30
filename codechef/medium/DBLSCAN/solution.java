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
		    int x=sc.nextInt();
		    int[] a=new int[n];
		    for(int i=0;i<n;i++) {
		        a[i]=sc.nextInt();
		    }
		    int sum=0;
		    for(int i=0;i<n;i++) {
		        sum+=a[i];
		    }
		    int res=x-sum;
		    int c=0;
		    for(int i=0;i<n;i++) {
		        if(a[i]==res) {
		            c++;
		        }
		    }
		    if(c==1) {
		        System.out.println("YES");
		    }
		    else {
		        System.out.println("NO");
		    }
		}
	}
}
