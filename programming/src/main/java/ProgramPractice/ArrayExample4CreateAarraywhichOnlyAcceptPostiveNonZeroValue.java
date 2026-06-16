package ProgramPractice;

import java.util.Scanner;

public class ArrayExample4CreateAarraywhichOnlyAcceptPostiveNonZeroValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the element in array");
		for(int i=0;i<n;i++)
		{
			
			int t=sc.nextInt();
			if(t>0)
			{
				a[i]=t;
			}
			else
			{
				i--;
			}
		}
		for(int i=0;i<n;i++)
		{
			System.out.println(a[i]);
		}

	}

}
