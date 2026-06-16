package JavaStream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {
	//count the number of names start with alphabet A, a
	@Test
	public void regular() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Arun");
		names.add("ankita");
		names.add("Ram");
		names.add("Akash");
		names.add("Shyam");
		int c = 0;
		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if (actual.startsWith("A") || actual.startsWith("a")) {
				c++;
			}

		}
		System.out.println(c + " the number of names start with alphabet A, a");
	}
	@Test
	public void streamFilter() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Arun");
		names.add("ankita");
		names.add("Rama");
		names.add("Akasha");
		names.add("Shyama");
		
		//Long c= names.stream().filter(s->s.startsWith("A")).count();
		//System.out.println(c + " the number of names start with alphabet A");
		Long d= names.stream().filter(s->
		{
			s.startsWith("A");
			return true;
		}).count();
		System.out.println(d);
		//print the all names of arraylist
		names.stream().forEach(s->System.out.println(s));
		//print all the names of arraylist whose length is greater than 4
		names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		//print first names of arraylist whose length is greater than 4
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
		

	}
	@Test
	public void streamMap() 
	{
		ArrayList<String> names = new ArrayList<String>();
		names.add("Arun");
		names.add("ankita");
		names.add("Ram");
		names.add("Akash");
		names.add("Shyam");
		//print names which have last letter as "a" with uppercase
		Stream.of("Abhijeet","Don","Alekhya","Adam","Rama").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
		.forEach(s->System.out.println(s));
		//print name which have first letter as a with uppercase and sorted
		List<String> name1=Arrays.asList("Abhijeet","Don","Alekhya","Adam","Rama");
		name1.stream().filter(s->s.startsWith("A")).map(s->s.toUpperCase())
		.forEach(s->System.out.println(s));
		
		//merge 2 different list
		Stream<String> newStream=Stream.concat(names.stream(), name1.stream());
		//newStream.sorted().forEach(s->System.out.println(s));
		boolean flag=newStream.anyMatch(s->s.equalsIgnoreCase("adam"));
		System.out.println(flag);
		Assert.assertTrue(flag);
		
		
	}
	@Test
	public void streamCollect()
	{
		List<String> ls=Stream.of("Abhijeet","Don","Alekhya","Adam","Rama").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
		.collect(Collectors.toList());
		System.out.println(ls);
		
		//Print unique number from the array
		//int value[]= {3,2,2,7,5,1,9,7};
		List<Integer> values=Arrays.asList(3,2,2,7,5,1,9,7);
		values.stream().distinct().forEach(s->System.out.println(s));
		
		// Sort the array using stream nad print 3 array
		List<Integer> li=values.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(li.get(2));
		
		
	}

}
