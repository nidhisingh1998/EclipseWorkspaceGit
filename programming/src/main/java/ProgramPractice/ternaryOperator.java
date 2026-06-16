package ProgramPractice;

import java.util.Scanner;

public class ternaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b,c, big;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number:");
		a=sc.nextInt();
		System.out.println("Enter 2nd number:");
		b=sc.nextInt();
		System.out.println("Enter 3rd number:");
		c=sc.nextInt();
		//greater btw two number by ternery operater
		big=a>b?a:b;
		System.out.println("Greater between two number:\t"+big);
		//Greatest between three number
		int d=a>b?a>c?a:c:b>c?b:c;
		System.out.println("Greater between three number:\t"+d);
		//print the grade of student according to marks if marks>80 then A, marks>60 then B, marks>60 then B
		int marks;
		System.out.println("Enter the marks:");
		marks=sc.nextInt();
		int grade=marks>80?'A':marks>60?'B':'C';
		System.out.println("Grade of Student"+grade);

	}

}
