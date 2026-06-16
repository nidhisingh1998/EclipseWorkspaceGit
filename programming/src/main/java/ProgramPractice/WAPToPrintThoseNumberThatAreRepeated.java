package ProgramPractice;

import java.util.Scanner;

public class WAPToPrintThoseNumberThatAreRepeated {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the element in array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int min=a[0]; int max=a[0], c=0;
		for(int i=0;i<n;i++)
		{
			if(min>a[i])
				min=a[i];
			if(max<a[i])
				max=a[i];
		}
		for(int i=0;i<n;i++)
		{
		for(int j=min;j<=max;j++)
		{
			if(j==a[i])
			{
				c++;
			}
		}
		if(c>1)
			System.out.println(a[i]+" repeated "+c+" times");
	}

	}

}
