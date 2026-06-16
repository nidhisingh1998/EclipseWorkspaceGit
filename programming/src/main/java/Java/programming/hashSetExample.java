package Java.programming;

import java.util.HashSet;
import java.util.Iterator;

public class hashSetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<Object> hs=new HashSet<Object>(); //in place of object we can use anything like Integer, String etc
		hs.add("USA");
		hs.add("UK");
		hs.add("India");
		hs.add("India");
		hs.add(1);
		hs.add('a');
		System.out.println(hs);
		System.out.println(hs.size());
		System.out.println(hs.isEmpty());
		System.out.println(hs.remove("UK"));
		HashSet<String> hs1=new HashSet<String>();
		System.out.println(hs1.isEmpty());
		Iterator <Object> i=hs.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}

	}

}
