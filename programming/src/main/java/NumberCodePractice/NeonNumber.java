package NumberCodePractice;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A Neon number is a number where the sum of the digits of its square is equal to the original number.
		//sum of digits of (n2)=n
		Scanner sc=new Scanner(System.in);
		int n,rev=0,rem,s=0;
		System.out.println("Enter a number:");
		n=sc.nextInt();
		int m= n*n;
		while(m>0)
		{
			rem=m%10;
			s=s+rem;
			m=m/10;
			
		}
		if(s==n)
			  System.out.println(n+" is Neon Number");
		else
			  System.out.println(n+" is not Neon Number");

	}

}
