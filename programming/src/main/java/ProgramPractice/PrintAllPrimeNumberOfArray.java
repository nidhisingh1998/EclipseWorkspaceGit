package ProgramPractice;

import java.util.Scanner;

public class PrintAllPrimeNumberOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n,c=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the element in array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Print array element");
		for(int i=0;i<n;i++)
		{
			System.out.println(a[i]);
		}
		for(int i=0;i<n;i++) 
		{
			c=0;
			for(int j=2;j<a[i];j++)
			{
				if(a[i]%j==0)
				{
					c++;
				}				
			}
			if(c==0)
			{
				System.out.println(a[i]+" is prime number of array");
			}
		}
			

	}

}
