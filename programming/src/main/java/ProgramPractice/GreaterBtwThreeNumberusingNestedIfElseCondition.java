package ProgramPractice;

import java.util.Scanner;

public class GreaterBtwThreeNumberusingNestedIfElseCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// take input three number from user and check numbers are equal or not if not then print the greatest number.
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter three numbers");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		if ((a==b) && (b==c) && (c==a))
		{
			System.out.println("All three numbers are equals");
		}
		else if ((a>b) && (a>c))
		{
			System.out.println(a+" is Greatest number");
		}
		else if(b>c)
		{
			System.out.println(b+" is Greatest number");
		}
		else
		{
			System.out.println(c+" is Greatest number");
		}
		//write a program to take number from user and check it is divisible by both 5 and 3
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		if((n%3==0) &&(n%5==0))
		{
			System.out.println(n+" is divisible by both 5 and 3 ");
		}else if((n%3==0) &&(n%5!=0))
		{
			System.out.println(n+" is divisible by 3 but not divisible by 5 ");
		}else if((n%3!=0) &&(n%5==0))
		{
			System.out.println(n+" is not divisible by 3 but divisible by 5 ");
		}else{
			{
				System.out.println(n+" is neither divisible by 3 nor divisble by 5");
			}
		}
		
	}

}
