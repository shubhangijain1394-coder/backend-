//wap to find the largest of 3 nos using nested if statement
import java.util.Scanner;
class largest3
{ 
	public static void main(String arg[])
	{
		int a,b,c,lar;

		Scanner sc=new Scanner(System.in);

		System.out.println("Enter three numbers:");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();

		if(a>b)
		{
			if(a>c)
			lar=a;
			else
			lar=c;
		}
		else
		{
			if(b>c)
			lar=b;
			else
			lar=c;
		}
		System.out.println("Largest no is :" + lar);
	}
}