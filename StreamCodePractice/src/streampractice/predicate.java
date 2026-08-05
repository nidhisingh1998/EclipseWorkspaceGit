package streampractice;

import java.util.function.Predicate;

public class predicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Ex1: check number is greater then 10 or not
		Predicate<Integer> p=i->(i>10);
		System.out.println(p.test(20));
		System.out.println(p.test(5));
		//Ex 2: check length of given String is greater then 4 or not
		Predicate<String> str=s->(s.length()>5);
		System.out.println(str.test("Nidhi"));
		System.out.println(str.test("Arun"));
		
		//Ex 3: print array ekement whose size is >4 from array

	}

}
