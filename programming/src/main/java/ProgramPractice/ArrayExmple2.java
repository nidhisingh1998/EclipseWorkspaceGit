package ProgramPractice;

import java.util.Scanner;

public class ArrayExmple2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int a[]=new int[n];
		int b[]=new int[n];
		System.out.println("Enter the element in array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int c=0;
		for(int i=0;i<n;i++)
		{
			if(a[i]%2!=0)
			{
				b[c++]=a[i];
			}
		}
		for(int i=0;i<n;i++)
		{
			if(a[i]%2==0)
			{
				b[c++]=a[i];
			}
		}
		for(int i=0;i<n;i++)
		{
			System.out.println(b[i]);
		}

	}

}
