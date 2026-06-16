package Java.programming;

public class ReverseaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="Rahul Shetty Academy";
		System.out.println(s);
		for(int i=s.length()-1; i>=0;i--)
		{
			System.out.print(s.charAt(i));
		}
		System.out.println();
		String[] splittedString=s.split("Shetty");
		System.out.println(splittedString[0]);
		System.out.println(splittedString[1]);
		System.out.println(splittedString[1].trim());
	}

}
