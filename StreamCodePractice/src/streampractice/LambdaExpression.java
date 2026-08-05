package streampractice;
@FunctionalInterface
interface cab1
{
	public void bookCab1();
}
public class LambdaExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		cab1 obj=()->System.out.println("Book cab using lambda expression...");
		obj.bookCab1();

	}

}
