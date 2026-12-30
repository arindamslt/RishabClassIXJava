package ASSIGNMENTS;

import java.util.Scanner;

public class Question2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a=0;
		  int b=1;
		  int c,n;
		  Scanner sc=new Scanner(System.in);
		  System.out.println("ENTER THE NUMBER TERM ");
		  n=sc.nextInt();
		  for(int i=1;i<=n;i++)
		  {
			   if(a%3==0)
			   {
			       System.out.print(a+" ");
			   }
			  c=a+b;
			  a=b;
			  b=c;
		  }
	}

}
