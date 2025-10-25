package string_buffer_examples;

/**
 * File Name: Example7.java
 * Entity: Example7
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example7
{
	// Replacement Of Character Sequence Using Replace(start, end, String s) Method
	public static void main(String[] args) {
		
		// Example: How To Replace The Character Sequence Object Inside StringBuffer
		StringBuffer sb2 = new StringBuffer("ABCED");
		sb2.replace(2,3,"X");
		System.out.println(sb2);
		
		StringBuffer sb3 = new StringBuffer("ABCDXYZ");
		sb3.replace(3,4,"S2P");
		System.out.println(sb3);
		
		StringBuffer sb4 = new StringBuffer("I Prefer Dark Mode");
		String word = "Dark";
		int startIndex = sb4.indexOf(word);
		int endIndex   = startIndex + word.length();
		
		sb4.replace(startIndex,endIndex,"Light");
		System.out.println(sb4);
	}
}
