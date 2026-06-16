package StringCodePractice;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String rev="";
		System.out.println("Enter a string:");
		String s=sc.nextLine();
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println("***************1. Reverse a String**********************");
		//Reverse a String
		System.out.println("Reversed String: "+rev);
		System.out.println("***************2. Check Palindrome String**********************");
		//Check Palindrome String
		if(s.equals(rev))
			System.out.println(s+" String is Palindrome String");
		else
			System.out.println(s+" String is not Palindrome String");
		System.out.println("*******************3. Count Vowels and Consonants*******************");
        //Count Vowels and Consonants
		int Vowels=0,Consonants=0;
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if((c>='a' && c<='z') || (c>='A' && c<='Z'))
			{
				if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u' || c=='A' || c=='E' || c=='I' || c=='O' || c=='U')
					Vowels++;
				else
					Consonants++;
			}
		}
		System.out.println("Number of Vowels:  "+Vowels);
		System.out.println("Number of Consonants:  "+Consonants);
		System.out.println("************4. Count Number of Words in String***************");
		//Count Number of Words in String
		String arr[] = s.split(" ");
		System.out.println("words:  "+arr.length);
		System.out.println("*************5. Remove Spaces from String*****************");
		//Remove Spaces from String
		System.out.println(s.replace(" ", ""));
		//Replace Spaces with - into the String
		System.out.println(s.replace(" ", "-"));
		//Replace Spaces with _ into the String
		System.out.println(s.replace(" ", "_"));
		System.out.println("*************6. Count Occurrence of Character*********************");
		//Count Occurrence of Character
		System.out.println("Enter the character");
		char ch=sc.next().charAt(0);
		int c=0;
		for(int i=0;i<s.length();i++)
		{
			if(ch==s.charAt(i))
				c++;
		}
		if(c>0)
			System.out.println("Character "+ch+" is present on the string "+s+" "+c+" times");
		else
			System.out.println("Character "+ch+" is not present on the string "+s);
		System.out.println("***************7. Find Duplicate Characters**********************");
		//Find Duplicate Characters
		for(int i=0;i<s.length();i++)
		{
			int count=0;
			for(int j=i+1;j<s.length();j++)
			{
				if(s.charAt(i)==s.charAt(j))
				{
					count++;
				}
			}
			if(count>0)
				System.out.println(s.charAt(i));
			
		}
		System.out.println("****************8. Reverse Each Word in Sentence***************");
		//Reverse Each Word in Sentence
		String [] Words=s.split(" ");
		for(String Word:Words)
		{
			String rev1="";
			for(int i=Word.length()-1;i>=0;i--)
			{
				rev1=rev1+Word.charAt(i);
			}
			System.out.print(rev1+" ");
			System.out.println();
		}
		System.out.println("****************9. Check Anagram:***********************");
		//Check Anagram: An Anagram means two strings contain the same characters with the same frequency, 
		//but the order can be different.
		System.out.println("Enter 1st string");
		String S1=sc.next();
		S1=S1.toLowerCase();
		System.out.println("Enter 2nd string");
		String S2=sc.next();
		S2=S2.toLowerCase();
		
		char a[]=S1.toCharArray();
		char b[]=S2.toCharArray();
		Arrays.sort(a);
		Arrays.sort(b);
		if(Arrays.equals(a, b)) 
			System.out.println(S1+" and "+S2+" is Anagram number");
		else
			System.out.println(S1+" and "+S2+" is not Anagram number");
		
		System.out.println("*************10. Swap Two Strings Without Third Variable*****************");
		//Swap Two Strings Without Third Variable
		System.out.println("Enter 1st string");
		String a1=sc.next();
		System.out.println("Enter 2nd string");
		String b1=sc.next();
		a1=a1+b1;
		b1=a1.substring(0, a1.length()-b1.length());
		a1=a1.substring(b1.length());
		System.out.println("After Swapping strings are:");
		System.out.println(a1+"  "+b1);
		System.out.println("*************14. Count Uppercase, Lowercase, Digits, Special Characters*****************");
		//Count Uppercase, Lowercase, Digits, Special Characters
		String str=sc.next();
		int upper = 0, lower = 0, digit = 0, special = 0;
		for(int i=0;i<str.length();i++)
		{
			ch=str.charAt(i);
			if(Character.isLowerCase(ch))
				lower++;
			else if(Character.isUpperCase(ch))
				upper++;
			else if(Character.isDigit(ch))
				digit++;
			else
				special++;
			
		}
		System.out.println("Uppercase: " + upper);
		System.out.println("Lowercase: " + lower);
		System.out.println("Digits: " + digit);
		System.out.println("Special Characters: " + special);
		
		
		
		
	}

}
