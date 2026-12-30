package ASSIGNMENTS;

import java.util.Scanner;

public class Niven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int n,num,d,sum=0;
  Scanner sc=new Scanner(System.in);
  System.out.println("ENTER THE NUMBER TO CHECK NIVEN NUMBER OR NOT ");
  n=sc.nextInt();
  num=n;
  while(n>0)
  {
	  d=n%10;//8 1
	  sum=sum+d;//8 9
	  n=n/10;//1/10 0
	  
  }
  //System.out.println(sum);
  if(num%sum==0)
  {
	  System.out.println("IT IS A NIVEN NUMBER");
  }
  else
  {
	  System.out.println("IT IS NOT A NIVEN NUMBER");
  }
	}

}
