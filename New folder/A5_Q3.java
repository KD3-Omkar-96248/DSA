import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OccurrenceOfWordCount 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a line of text : ");
		String line = sc.nextLine();
		
		String[] words = line.trim().split("\\s+");
		
		Map <String, Integer> wordCounts = new HashMap <>();
		for (String word : words)
		{
			word = word.toLowerCase();
			wordCounts.put(word, wordCounts.getOrDefault(word,  0) + 1);
		}
		
		System.out.println("word Occurrences :");
		for (Map.Entry <String, Integer> entry : wordCounts.entrySet())
		{
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}
		sc.close();
	}

}
