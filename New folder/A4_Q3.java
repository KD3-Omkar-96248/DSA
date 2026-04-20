import java.util.Scanner;

public class LinearSearchAlgorithm 
{
	public static int findNthOccurrence (int [] arr, int target, int n)
	{
		int count = 0;
		for (int i = 0; i < arr.length; i++)
		{
			if (arr[i] == target)
			{
				count++;
				if (count == n)
				{
					return i;
				}
			}
		}
		return -1;
	}
	public static void main (String[] args)
	{
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter the size of the array : ");
		int size = sc.nextInt();
		int [] array = new int [size];
		
		System.out.println("Enter " + size + "elements :");
		for (int i = 0; i < size; i++)
		{
			array[i] = sc.nextInt();
		}
		
		System.out.println("Enter the element to find : ");
		int target = sc.nextInt();
		
		System.out.println("Enter the occurrence number (n) : ");
		int n = sc.nextInt();
		
		int index = findNthOccurrence (array, target, n);
		if (index != -1)
		{
			System.out.println("The " + n + " rd occurrence of " + target + " is at index : " + index);
		}
		else
		{
			System.out.println("The " + n + " rd occurrence of " + target + " is not found. ");
		}
		
		sc.close ();
	}
}
