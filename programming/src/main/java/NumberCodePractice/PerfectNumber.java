package NumberCodePractice;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A Perfect Number is a positive number that is equal to the sum of its proper divisors 
		//(excluding the number itself).
		Scanner sc=new Scanner(System.in);
		int n,rem,sum=0;
		System.out.println("Enter a number:");
		n=sc.nextInt();
		int m=n;
		for(int i=1;i<n;i++)
		{
			if(n%i==0)
			{
				sum=sum+i;
			}
		}
		if(m==sum)
			System.out.println(m+" is perfect Number");
		else
			System.out.println(m+" is not perfect Number");

	}

}
