import java.util.Scanner;

public class InsertionSort 
{
	public static void insertionSort (int[] arr)
	{
		for (int i = 1; i < arr.length; i++)
		{
			int key = arr[i];
			int j = i - 1;
			
			while (j >= 0 && arr[j] < key)
			{
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1] = key;
		}
}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the size of the array : ");
		int size = sc.nextInt();
		
		int[] array = new int[size];
		System.out.println("Enter " + size + " elements :");
		
		for (int i = 0; i < size; i++)
		{
			array [i] = sc.nextInt();
		}
			insertionSort (array);
	
			System.out.println("Array sorted in descending order : ");
			for (int num : array)
			{
				System.out.println(num + " ");
			}
			sc.close ();
		}
	}

