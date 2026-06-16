package NumberCodePractice;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//An Armstrong number (also called a Narcissistic number) is a number that is equal 
		//to the sum of its own digits each raised to the power of the number of digits.
		Scanner sc=new Scanner(System.in);
		int n,rev=0,rem,s=0;
		System.out.println("Enter a number:");
		n=sc.nextInt();
		int n1=n;
		while(n>0)
		{
			rem=n%10;
			s=s+(rem*rem*rem);
			n=n/10;
		}
		if(s==n1)
		  System.out.println(n1+" is Armstrong Number");
		else
		  System.out.println(n1+" is not Armstrong Number");
			

	}

}
