package ProgramPractice;

import java.util.Scanner;

public class WAPToPrintSumOfAllEvenAndOddNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n,SumEven=0,SumOdd=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		n=sc.nextInt();
		int a[]=new int[n];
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
			if(a[i]%2==0)
				SumEven+=a[i];
			else
				SumOdd+=a[i];
		}
		System.out.println("Sum of all even number of array:"+SumEven);
		System.out.println("Sum of all odd number of array:"+SumOdd);

	}

}
