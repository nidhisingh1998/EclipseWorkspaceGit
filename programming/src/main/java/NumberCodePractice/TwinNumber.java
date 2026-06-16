package NumberCodePractice;

import java.util.Scanner;

public class TwinNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A twin number (commonly called twin primes) means two numbers whose difference is 2 and both are prime numbers.
		Scanner sc=new Scanner(System.in);
		int n,m;
		System.out.println("Enter first number:");
		n=sc.nextInt();
		System.out.println("Enter second number:");
		m=sc.nextInt();
		int c1=0,c2=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
				c1++;
		}
		for(int i=1;i<=m;i++)
		{
			if(m%i==0)
				c2++;
		}
		if(c1==2 && c2==2 && Math.abs(n-m)==2)
			System.out.print("Numbers are twisted number");
		else
			System.out.print("Numbers are not twisted number");

	}

}
