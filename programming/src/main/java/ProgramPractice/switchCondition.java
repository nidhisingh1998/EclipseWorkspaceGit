package ProgramPractice;

import java.util.Scanner;

public class switchCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int F,C,n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your choice:");
		n=sc.nextInt();
		switch(n)
		{
		  case 1:
			  System.out.println("Enter Farenhite to Celcius temperature :");
			  F=sc.nextInt();
			  C=(((F-32)*5)/9);
			  System.out.println("After conversion of Farenhite to Celcius temperature Celcius Temperature:\t"+C);
			  break;
		  case 2:
			  System.out.println("Enter Celcius to Farenhite temperature :");
			  C=sc.nextInt();
			  System.out.println("After conversion of Celcius to Farenhite temperature Farenhite Temperature:\t"+C);
			  break;
		 default:
			 System.out.println("Wrong Choice");
		}
	}

}
