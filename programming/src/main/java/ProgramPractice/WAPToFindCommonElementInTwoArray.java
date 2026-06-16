package ProgramPractice;

import java.util.Scanner;

public class WAPToFindCommonElementInTwoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the element in 1st array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int b[]=new int[n];
		System.out.println("Enter the element in 2nd array");
		for(int i=0;i<n;i++)
		{
			b[i]=sc.nextInt();
		}
		int max1=a[0],min1=a[0],max2=b[0],min2=a[0],find=0;
		for(int i=0;i<n;i++)
		{
			if(a[i]<min1)
			 min1=a[i];
			if(a[i]>max1)
			  max1=a[i];
				
		}
		for(int i=0;i<n;i++)
		{
			if(b[i]<min2)
			 min2=b[i];
			if(a[i]>max1)
			  max2=b[i];
				
		}
		int max=Math.max(max1, max2);
		int min=Math.min(min1, min2);
		for(int i=min;i<=max;i++)
		{
			int f1=0,f2=0;
			for(int j=0;j<n;j++)
			{
				if(i==a[j])
					f1=1;
			}
			for(int j=0;j<n;j++)
			{
				if(i==b[j])
					f2=1;
			}
			if((f1==1) && (f2==1))
			{
                find=1;
				System.out.println(i+" is comman element in both the array.");
			}
		}
		if(find==0)
			System.out.println("There is no comman element in both the array.");
	}

}
