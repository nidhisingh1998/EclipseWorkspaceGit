package Java.programming;

public class thisKeyword {
	int a=2;
	public void getData()
	{
		int a=3;
		int b=a+this.a;
		System.out.println(a);
		System.out.println(this.a);
		System.out.println(b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		thisKeyword td=new thisKeyword();
		td.getData();
		

	}

}
