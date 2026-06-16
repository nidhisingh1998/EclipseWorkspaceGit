package ProgramPractice;

import java.util.Scanner;

public class SearchingUserEnterElementOnArrayAndPrintTheIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int flag=0, p,index;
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
		System.out.println("Enter a number which you want to search:");
		p=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			if(p==arr[i])
			{
				flag=1;
				System.out.println(p+" is found at index: "+i);
				break;
			}	
		}
		if(flag==0)
		{
			System.out.println("Element is not found in the given array");
		}
		

	}

}
