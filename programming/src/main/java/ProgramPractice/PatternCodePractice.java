package ProgramPractice;

public class PatternCodePractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("1. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=5;j>=i;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("2. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("3. *******************************************************************************");
		for(int i=5;i>=1;i--)
		{
			for(int j=5;j>=i;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
	  System.out.println("4. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=i;j>=1;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("5. *******************************************************************************");
		for(int i=5;i>=1;i--)
		{
			for(int j=i;j<=5;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("6. *******************************************************************************");
		for(int i=5;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("7. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=5;j>=i;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("8. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=i;j<=5;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("9. *******************************************************************************");
		for(int i=5;i>=1;i--)
		{
			for(int j=i;j>=1;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("10. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=i;j>=1;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("11. *******************************************************************************");
		for(int i=5;i>=1;i--)
		{
			for(int j=i;j<=5;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("12. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				if(j%2!=0)
				 System.out.print("1 ");
				else
				 System.out.print("2 ");	
			}
			System.out.println();
		}
		System.out.println("13. *******************************************************************************");
		int n=1;
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(n+" ");
				n++;
			}
			System.out.println();
		}
		System.out.println("14. *******************************************************************************");
		int n1=1;
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{ 
				if(n1<10)
				 System.out.print("0"+n1+" ");
				else
				 System.out.print(n1+" ");	
				n1++;
			}
			System.out.println();
		}
		System.out.println("15. *******************************************************************************");
		for(int i=9;i>=1;i-=2)
		{
			for(int j=i;j>=1;j-=2)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("16. *******************************************************************************");
		for(int i=1;i<=9;i+=2)
		{
			for(int j=i;j>=1;j-=2)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("17. *******************************************************************************");
		int n3=64;
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print((char)(n3+j)+" ");
			}
			System.out.println();
		}
		System.out.println("19. *******************************************************************************");
		int n4=15;
		for(int i=5;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				if(n4<10)
				  System.out.print("0"+n4+" ");
				else
				  System.out.print(n4+" ");	
				n4--;
			}
			System.out.println();
		}
		System.out.println("20. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				if(j%2!=0)
				 System.out.print("1 ");
				else
				 System.out.print("0 ");	
			}
			System.out.println();
		}
		System.out.println("21. *******************************************************************************");
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				if(j%2!=0)
				 System.out.print("* ");
				else
				 System.out.print("# ");	
			}
			System.out.println();
		}
		
	}

}
