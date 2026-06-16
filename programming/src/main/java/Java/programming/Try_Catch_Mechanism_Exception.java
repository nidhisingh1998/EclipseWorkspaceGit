package Java.programming;

import java.util.Scanner;

public class Try_Catch_Mechanism_Exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		int b=Sc.nextInt(); int c=Sc.nextInt(); int k=0;
		try {
			k=b/c;
			System.out.println(k);
			
		}
		catch (ArithmeticException ae)
		{
			System.out.println("I catched Arithmetic error/ Exception");
		}
		catch(Exception e)
		{
			System.out.println("I catched the error/Exception");
		}
		System.out.println("K:\t"+k);
		try {
			int arr[]=new int[5];
			System.out.println(arr[7]);
		}
		catch(IndexOutOfBoundsException ibe)
		{
			System.out.println("I catched the IndexOutOfBound Exception");
		}
		
		catch(Exception e)
		{
			System.out.println("I catched the error/Exception");
		}
		finally
		{
			System.out.println("Delete Cookies");
		}
		
		
		

	}

}
