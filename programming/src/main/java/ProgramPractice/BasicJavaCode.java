package ProgramPractice;

import java.util.Scanner;

public class BasicJavaCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello World");
		System.out.println("Welcome to basic Java programm");
		int a=10, b=20, c;
		c=a+b;
		System.out.println("Sum of two number which is already define\t"+c);
		//add two number by taking the input from user.
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number:");
		a=sc.nextInt();
		System.out.println("Enter 2nd number:");
		b=sc.nextInt();
		c=a+b;
		System.out.println("Sum of two number which is given by user\t"+c);
		//write a program to find the area of rectangle by taking width and height from user
		int width, height, parameter, area;
		System.out.println("Enter the width of rechtangle:");
		width=sc.nextInt();
		System.out.println("Enter the height of rechtangle:");
		height=sc.nextInt();
		parameter=((2*width)+(2*height));
		area=width*height;
		System.out.println("Rectangle parameters is \t"+parameter);
		System.out.println("Rectangle Area is \t"+area);

	}

}
