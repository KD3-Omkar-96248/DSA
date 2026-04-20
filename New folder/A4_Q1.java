import java.util.Scanner;

public class BinaryOfDecimal 
{
	public static void printBinary (int n)
	{
		if (n > 1)
		{
			printBinary (n/2);
		}
		System.out.print(n % 2);
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.print ("Enter a decimal number : ");
		int decimalNumber = sc.nextInt();
		
		System.out.println("Binary of " + decimalNumber + " is :  ");
		printBinary (decimalNumber);
		System.out.println();
		
		sc.close ();
	}

}
