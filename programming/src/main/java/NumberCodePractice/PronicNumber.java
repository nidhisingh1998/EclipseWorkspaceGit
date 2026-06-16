package NumberCodePractice;

import java.util.Scanner;

public class PronicNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A Pronic Number is a number that is the product of two consecutive integers.
		Scanner sc=new Scanner(System.in);
		int n,rem,sum=0;
		System.out.println("Enter a number:");
		n=sc.nextInt();
		int m=n;
		int c=0;
		for(int i=1;i<n;i++)
		{
			if(i*(i+1)==n)
				c=1;
		}
		if(c==1)
			System.out.println(n+" is Pronic Number");
		else
			System.out.println(n+" is not Pronic Number");

	}

}
