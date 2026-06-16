package ProgramPractice;

import java.util.Scanner;

public class GreaterBtwTwoNumberusingPredefinedMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b,c, max,min;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number:");
		a=sc.nextInt();
		System.out.println("Enter 2nd number:");
		b=sc.nextInt();
		System.out.println("Enter 3rd number:");
		c=sc.nextInt();
		//maximum and minimum number between two  number using pre-defined method Math.max(), Math.min()
		max=Math.max(a, b);
		System.out.println("maximum number between two  number using pre-defined method Math.max()\t"+max);
		min=Math.min(a, b);
		System.out.println("minimum number between two  number using pre-defined method Math.min()\t"+min);
		//maximum and minimum number between three  number using pre-defined method Math.max(), Math.min()
		max=Math.max(a, Math.max(b, c));
		System.out.println("maximum number between three  number using pre-defined method Math.max()\t"+max);
		min=Math.min(a, Math.min(b, c));
		System.out.println("minimum number between two  number using pre-defined method Math.min()\t"+min);
		//print the 2nd highest number btw three number
		int secondHighestnumber=((a+b+c)-max-min);
		System.out.println("secondHighestnumber btw three number"+secondHighestnumber);
		

	}

}
