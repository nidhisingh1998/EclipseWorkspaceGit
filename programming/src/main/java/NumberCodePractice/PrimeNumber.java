package NumberCodePractice;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int n1=n,c=0;
		for(n=2;n<n1;n++)
		{ 
			if(n1%n==0) 
			{
				c++;
			}
		}
		if(c==0)
			System.out.println(n1+" is prime number");
		else
			System.out.println(n1+" is not prime number");

	}

}
