package NumberCodePractice;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int rev=0, rem, n1=n;
		while(n>0)
		{
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
			
		}
		if(rev==n1)
		{
			System.out.println(n1+" is Palindrome Number number");
		}
		else
		{
			System.out.println(n1+" is not Palindrome Number number");
		}

	}

}
