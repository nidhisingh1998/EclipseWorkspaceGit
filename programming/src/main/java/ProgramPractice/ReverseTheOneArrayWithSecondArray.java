package ProgramPractice;

import java.util.Scanner;

public class ReverseTheOneArrayWithSecondArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		n=sc.nextInt();
		int a[]=new int[n];
		int b[]=new int[n];
		System.out.println("Enter the element in array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Print 1st array element");
		for(int i=0;i<n;i++)
		{
			System.out.println(a[i]);
		}
		for(int i=0;i<n;i++)
		{
			b[i]=a[n-i-1];
		}
		System.out.println("Print 2nd array element after reverse the 1st array");
		for(int i=0;i<n;i++)
		{
			System.out.println(b[i]);
		}
				

	}

}
