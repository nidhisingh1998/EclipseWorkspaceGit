package Java.programming;

public class Pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,n=1, k=1;
		System.out.println("pattern code writtting");
		System.out.println(n);
		for(i=1;i<=10;i++) 
		{
			System.out.println(i);
		}
		for(i=4;i>0;i--) {
			for(j=1;j<=i;j++) {
				System.out.print(n+ "  ");
				n++;
			}
			System.out.println();
		}
		System.out.println("*********************");
		for(i=1;i<=4;i++) {
			for(j=1;j<=i;j++) {
				System.out.print(k+ "  ");
				System.out.print("\t");
				k++;
			}
			System.out.println();
		}
		System.out.println("*********************");
		for(i=1;i<=4;i++) {
			for(j=1;j<=i;j++) {
				System.out.print(j);
				System.out.print("\t");
			}
			System.out.println();
		}
		System.out.println("*********************");
		int m=3;
		for(i=1;i<=5;i++) {
			for(j=1;j<=i;j++) {
				//int num=((2*i)+i);
				System.out.print(m);
				System.out.print("\t");
				m=((2*i)+i);
			}
			System.out.println();
		}
		
	}

}
