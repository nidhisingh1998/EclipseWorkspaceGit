package NumberCodePractice;

import java.util.Scanner;

public class DisariumNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A Disarium number is a number in which the sum of its digits powered with their respective 
		//positions is equal to the original number.
		Scanner sc=new Scanner(System.in);
		int n,m,rem,s=0;
		System.out.println("Enter a number:");
		n=sc.nextInt();
		int p=Integer.toString(n).length();
		m=n;
		while(n>0)
		{
			rem=n%10;
			s=s+(int)Math.pow(rem, p);
			p--;
			n=n/10;
			
		}
		if(s==m)
			  System.out.println(m+" is Disarium Number");
		else
			  System.out.println(m+" is not Disarium Number");

	}

}
