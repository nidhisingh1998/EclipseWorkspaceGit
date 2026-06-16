package NumberCodePractice;

import java.util.Scanner;

public class NivenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A Niven number (also called a Harshad number) is a number that is completely 
		//divisible by the sum of its digits.
		Scanner sc=new Scanner(System.in);
		int n,rem,sum=0;
		System.out.println("Enter a number:");
		n=sc.nextInt();
		int m=n;
		while(n>0)
		{
			rem=n%10;
			sum=sum+rem;
			n=n/10;
			
		}
		if(m%sum==0)
	      System.out.println(m+" is Niven Number");
		else
		  System.out.println(m+" is not Niven Number");


	}

}
