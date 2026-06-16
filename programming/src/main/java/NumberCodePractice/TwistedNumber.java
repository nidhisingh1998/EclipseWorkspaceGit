package NumberCodePractice;

import java.util.Scanner;

public class TwistedNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int c1=0,c2=0,rev=0,rem,n1=n;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
				c1++;
		}
		while(n>0)
		{
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		for(int i=1;i<=rev;i++)
		{
			if(rev%i==0)
				c2++;
		}
		if(c1==2 && c2==2)
			System.out.println("Number is Twisted Number");
		else
			System.out.println("Number is not Twisted Number");
		
	}

}
