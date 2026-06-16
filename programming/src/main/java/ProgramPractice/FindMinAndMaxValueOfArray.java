package ProgramPractice;

import java.util.Scanner;

public class FindMinAndMaxValueOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("print the element of array:");
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]);
		}
		int min=arr[0],max=arr[0];
		for(int i=0;i<n;i++)
		{
			if(min>arr[i])
			{
				min=arr[i];
			}
			if(max<arr[i])
			{
				max=arr[i];
			}
		}
		System.out.println("Minimum number of array"+min);
		System.out.println("Maximum number of array"+max);
	}

}
