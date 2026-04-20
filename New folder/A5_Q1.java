package com.sunbeam;

import java.util.*;

public class Test 
{
	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input elements
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) 
        {
            arr[i] = sc.nextInt();
        }

        // Find mode
        int mode = findMode(arr);

        System.out.println("Mode of the array is: " + mode);
    }

    public static int findMode(int[] arr) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : arr)
        {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int mode = arr[0];
        int maxCount = 0;

        // Find element with highest frequency
        for (Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            if (entry.getValue() > maxCount) 
            {
                maxCount = entry.getValue();
                mode = entry.getKey();
            }
        }

        return mode;
    }
}
