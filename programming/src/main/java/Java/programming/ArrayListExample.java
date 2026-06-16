package Java.programming;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Object> a = new ArrayList<Object>();
		a.add("Rahul");
		a.add("Selenium");
		a.add("Java");
		a.add("Java");
		a.add(1);
		a.add("1");
		a.add(null);
		System.out.println(a);
		a.add(3, "Practice");
		System.out.println(a);
		System.out.println(a.contains("Selenium"));
		System.out.println(a.indexOf("Selenium"));
		a.remove(1);
		System.out.println(a);
		a.remove("null");
		System.out.println(a);
		System.out.println(a.get(2));
		System.out.println(a.size());
		System.out.println(a.contains("Selenium"));
		System.out.println(a.indexOf("Java"));
		System.out.println(a.isEmpty());
		ArrayList<String> b=new ArrayList<String>();
		System.out.println(b.isEmpty());
		
	}

}
