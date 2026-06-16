package ProgramPractice;

import java.util.Scanner;

public class WAPToSearchTheGivenRollNumberIfNumberFoundThenPrintNameAndMarksOfThatRollNumberLinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int marks[]=new int[n];
		int roll[]=new int[n];
		String name[]=new String[n];
		System.out.println("Enter the marks in marks array");
		for(int i=0;i<n;i++)
		{
			marks[i]=sc.nextInt();
		}
		System.out.println("Enter the roll number in roll number array");
		for(int i=0;i<n;i++)
		{
			roll[i]=sc.nextInt();
		}
		System.out.println("Enter the name in name array");
		for(int i=0;i<n;i++)
		{
			name[i]=sc.next();
		}
		System.out.println("Enter the roll number which you want to search");
		int p=sc.nextInt();
		int f=0;
		for(int i=0;i<n;i++)
		{   
			if(p==roll[i])
			{
				f=1;
				System.out.println("The name of student is "+name[i]+" and marks of student is "+marks[i]);
				break;
			}

		}
		if(f == 0) {
			System.out.println("Roll number not found");
		}
		
		
		
	}

}
