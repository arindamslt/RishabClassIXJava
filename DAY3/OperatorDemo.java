package ASSIGNMENTS;

import java.util.Scanner;

public class OperatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int x=10;
  int y=5;
  System.out.println("ARITHMETIC OPERATOR======");
  System.out.println(x+y);
  System.out.println(x-y);
  System.out.println(x*y);
  System.out.println(x/y);
  System.out.println(x/y);
  System.out.println("RELATIONAL OPERATOR===");
  System.out.println(x>y);
  System.out.println(x<y);
  System.out.println(x>=y);
  System.out.println(x<=y);
  System.out.println(x!=y);
  System.out.println("LOGICAL OPERATOR");
  Scanner sc=new Scanner(System.in);
  System.out.println("ENTER YOUR AGE");
  int age=sc.nextInt();
  System.out.println("ENTER YOUR PERCENTAGE");
  double per=sc.nextDouble();
  //System.out.println(age>18 && per>85);
  System.out.println(age>18 || per>85);
  System.out.println("ASSIGNMENT OPERATOR==");
  int a=10;
  int b=a;
  System.out.println(a);
  System.out.println(b);
  a+=5;//a=a+5;
  System.out.println(a);
  a*=5;//a=a*5
  System.out.println(a);
  a/=5;//a=a/5
  System.out.println(a);
  a-=5;//a=a-5
  System.out.println(a);
  System.out.println("INCREMENT AND DECREMENT OPERATOR");
  int c=15;
 System.out.println(c);
 // int d=++c;
  //System.out.println(d);
  int e=c++;
  System.out.println(e);
  int f=20;
  //System.out.println(++f);
  System.out.println(f++);
  System.out.println(f);
  int z=50;
  System.out.println(z);
  //System.out.println(--z);
  System.out.println(z--);
  System.out.println(z);
  int i=25;
  int j=20;
  System.out.println("TERNARY OPERATOR====");
  int max=i>j?i:j;
  System.out.println("MAX VALUE:"+max);
  
  
  
  
	}

}
