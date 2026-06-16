//Print the minimum number if I got the minimum number find out the maximum number of that column from the above martrix
// 2  4  5
// 3  4  7
// 1  2  9 
//Step1: Find the minimum number. Step 2: Identify the column of minimum number. Step 3: Find the maximum number in identified coloumn
package Java.programming;

public class ArrayProgramming2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{2,4,5},{3,0,10},{1,12,9}};
		int min=a[0][0], mincolumn = 0;
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(a[i][j]<min)
				{
					min=a[i][j];
					mincolumn=j;
				}
			}
		}
		int k=0, max=a[0][mincolumn];
		while(k<3) 
		{
			if(a[k][mincolumn]>max)
			{
				max=a[k][mincolumn];
			}
			k++;
		}
		System.out.println(min);
		System.out.println(max);

	}

}
