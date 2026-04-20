import java.util.Scanner;

public class LastOccurrenceLinearSearch 
{
	public static int LastOccurrenceLinearSearch (int[] arr, int key)
	{
		int lastindex = -1;
		for (int i = 0; i < arr.length; i++)
		{
			if (arr[i] == key)
			{
				lastindex = i;
			}
		}
		return lastindex;
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the size of the array : ");
		int size = sc.nextInt();
		
		int[] array = new int[size];
		System.out.println("Enter " + size + " 5" + "elements :");
		for (int i = 0; i < size; i++)
		{
			array [i] = sc.nextInt();
		}
		
		System.out.println("Enter the key to find its last occurrence : ");
		int key = sc.nextInt();
		
		int lastindex = LastOccurrenceLinearSearch(array, key);
		if(lastindex != -1)
		{
			System.out.println("The last occurrence of " + key + " is at index : " + lastindex);
			
		}
		else
		{
			System.out.println("Key not found in the array");
		}
		
		sc.close ();
		
	}

}
