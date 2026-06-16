package ProgramPractice;

import java.util.Scanner;

public class WAPtoSumAndAvgOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0, avg;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.print("Enter the element in array:");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("print the element of array:");
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]);
		}
		for(int i=0;i<n;i++)
		{
			sum=sum+arr[i];
		}
		avg=sum/n;
		System.out.println("Sum of the array: "+sum);
		System.out.println("Average of the array: "+avg);

	}

}
