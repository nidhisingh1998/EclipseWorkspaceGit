//Print the minimum and maximum number from the above martrix
// 2  4  5
// 3  4  7
// 1  2  9 
package Java.programming;

public class ArrayProgramming {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{2,4,5},{3,4,7},{1,2,9}};
		int min=a[0][0], max=a[0][0];
		for(int i=0;i<3;i++)
		{
			for(int j=0; j<3; j++) 
			{
				if(a[i][j]<min) //2
				{
					min=a[i][j];
				}
				if(a[i][j]>max) //2
				{
					max=a[i][j];
				}
				
			}
		}
		System.out.println("minimum number of the given array:\t"+min);
		System.out.println("maximum number of the given array:\t"+max);
}

}
