package NumberCodePractice;

import java.util.Scanner;

public class KrishnamurthyNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A Krishnamurthy number (also called a Strong number) is a number in which the sum of the 
		//factorials of its digits is equal to the original number.(sum of factorials of digits=original number)
		Scanner sc=new Scanner(System.in);
		int n,rem,sum=0;
		System.out.println("Enter a number:");
		n=sc.nextInt();
		int m=n;
		while(n>0)
		{
			rem=n%10;
			int f=1;
			for(int i=1;i<=rem;i++)
			{
				f=f*i;
			}
			sum=sum+f;
			n=n/10;
		}
		if(sum==m)
			  System.out.println(m+" is Krishnamurthy Number");
		else
			  System.out.println(m+" is not Krishnamurthy Number");


	}

}
