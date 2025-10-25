package string_buffer_examples;

/**
 * File Name: Example6.java 
 * Entity: Example6
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description: 
 */
 
public class Example6
{
	public static void main(String[] args)
	{
		// Example: Searching Methods In String Buffer
		StringBuffer sb = new StringBuffer("Java Made Easy");
		
		// IndexOf(String s) searches for the character from left to right
		int foundIndex = sb.indexOf("a");
		System.out.println("Index Of Character 'a' StringBuffer : ");
		System.out.println(foundIndex);
		
		foundIndex = foundIndex + 1;
		foundIndex = sb.indexOf("a",foundIndex);
		System.out.println("Index Of Character 'a' After Its First Occurrence");
		System.out.println(foundIndex);
		
		foundIndex = foundIndex + 1;
		foundIndex = sb.indexOf("a",foundIndex);
		System.out.println("Index Of Character 'a' After Its Second Occurrence");
		System.out.println(foundIndex);
		
		// LastIndexOf(String s) searches for the character from right to left
		foundIndex = sb.lastIndexOf("a");
		System.out.println("Index Of Character 'a' In StringBuffer : ");
		System.out.println(foundIndex);
		
		foundIndex =  foundIndex-1;
		foundIndex = sb.lastIndexOf("a",foundIndex);
		System.out.println("Index Of Character 'a' After Its First Occurrence");
		System.out.println(foundIndex);
		
		foundIndex =  foundIndex-1;
		foundIndex = sb.lastIndexOf("a",foundIndex);
		System.out.println("Index Of Character 'a' After Its Second Occurrence");
		System.out.println(foundIndex);
		
	}
}
