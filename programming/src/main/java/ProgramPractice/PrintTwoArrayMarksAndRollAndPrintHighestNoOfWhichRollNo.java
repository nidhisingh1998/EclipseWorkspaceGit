package ProgramPractice;

import java.util.Scanner;

public class PrintTwoArrayMarksAndRollAndPrintHighestNoOfWhichRollNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int p=0,n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of marks and rollno array:");
		n= sc.nextInt();
		int marks[]=new int[n];
		int roll[]=new int[n];
		System.out.println("Enter the marks in array:");
		for(int i=0;i<n;i++)
		{
			marks[i]=sc.nextInt();
			 
		}
		System.out.println("Enter the roll number in array:");
		for(int i=0;i<n;i++)
		{
			roll[i]=sc.nextInt();
			 
		}
		System.out.println("Print the marks and roll array:");
		for(int i=0;i<n;i++)
		{
			System.out.println(marks[i]);
			System.out.println(roll[i]);
			
		}
		int max=marks[0];
		for(int i=0;i<n;i++)
		{
			if(max<marks[i])
			{
				max=marks[i];
				p=i;
			}
		}
		System.out.println("Highest marks"+max+" of roll number"+roll[p]);
		

	}

}
