package ProgramPractice;

public class LoopPracticeCode {
	
	
	public static void main(String[] args) 
	{
		//1,3,5,7,9,11,13,15,17,19....
		for(int i=1;i<50;i+=2) 
		{
			System.out.print(i+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//100,90,80,........10
		for(int i=10; i>=1;i--)
		{
			System.out.print(i*10+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//1,4,9,16,25
		for(int i=1; i<=10;i++)
		{
			System.out.print(i*i+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//1, 8, 27, 64
		for(int i=1; i<=10;i++)
		{
			System.out.print((i*i*i)+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//1/2, 2/3,3/4,4/5
		for(int i=1;i<=10;i++)
		{
			System.out.print(i+"/"+(i+1)+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//2,5,10,17,26,.....101
		for(int i=1; i<=10;i++)
		{
			System.out.print(((i*i)+1)+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//1, 11, 111, 1111, .......
		int s=0;
		for(int i=0;i<=10;i++)
		{
			s=s*10+1;
			System.out.print(s+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//1, 12, 123, 1234, .......
		int s1=0;
		for(int i=1;i<=10;i++)
		{
			s1=s1*10+i;
			System.out.print(s1+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
	   //.5, .55, .555, .5555, .55555, ....
		int s3=0;
		for(int i=1;i<=10;i++)
		{
			s3=(s3*10)+1;
			System.out.print((5*s3)/Math.pow(10,i)+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
	   //.3, 3.3, 33.3, 333.3, ....
		int s4=0;
		for(int i=1;i<=10;i++)
		{
			s4=(s4*10)+1;
			System.out.print((3*s4)/Math.pow(10,1)+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//Fibonacci Series
		//0 1 1 2 3 5 8 13,......
		int a=0, b=1, c=0;
		System.out.print(a+"  ");
		System.out.print(b+"  ");
		for(int i=1; i<=10; i++)
		{
			c=a+b;
			System.out.print(c+" ");
			a=b;
			b=c;
					
		}
		System.out.println("[Fibonacci Series]");
		//Tribonacci Series
		//0 1 1 2 4 7 13 24
		System.out.println("*******************************************************************************");
		int a1=0, b1=1, c1=1, d1=0;
		System.out.print(a1+"  ");
		System.out.print(b1+"  ");
		System.out.print(c1+"  ");
		for(int i=1;i<=10;i++) 
		{
			d1=a1+b1+c1;
			System.out.print(d1+" ");
			a1=b1;
			b1=c1;
			c1=d1;			
		}
		System.out.println("[Tribonacci Series]");
		System.out.println("*******************************************************************************"); 
		//0 1 2 5 12 29 70 169 .....
		int p1=0,p2=1,p3=0;
		System.out.print(p1+"  ");
		System.out.print(p2+"  ");
		for(int i=1; i<=10; i++)
		{
			p3=(p1+(2*p2));
			System.out.print(p3+"  ");
			p1=p2;
			p2=p3;
		}
		System.out.println("[Pell Series]");
		System.out.println("*******************************************************************************");
		//1 2 6 24 120 ......
		int f=1;
		for(int i=1; i<=10;i++)
		{
			f=f*i;
			System.out.print(f+"  ");
		}
		System.out.println("[Finbonacci Series]");
		System.out.println("*******************************************************************************");
		//1 3 9 19 33 51 73
		for(int i=0;i<=10;i++)
		{
			System.out.print(((i*i)*2)+1+"  ");
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		//1  -8  27  -64  125  -216  343  -512  729  -1000  
		for(int i=1; i<=10;i++)
		{
			s=(int) Math.pow(i, 3);
			if(i%2!=0)
			{
				System.out.print(s+"  ");
			}
			else 
			{
				System.out.print("-"+s+"  ");
			}
		}
		System.out.println();
		System.out.println("*******************************************************************************");
		for (int i=1;i<=10;i++)
		{
			if(i%2==0)
			{
				System.out.print("@  ");
			}
			else
			{
				System.out.print("*  ");
			}
		}
		
	}
	
}
