package ProgramPractice;

import java.util.Scanner;

public class WAPToPrintFrequencyOfElementInArray {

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
		for(int i=min;i<=max;i++)
		{
			int c=0;
			for(int j=0;j<n;j++)
			{
			if(i==arr[j])
			{
				c++;
			}
		    }
			if(c>0)
				System.out.println(i+"--->"+c);
			  
		}

	}
}

