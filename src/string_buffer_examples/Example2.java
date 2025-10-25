package string_buffer_examples;

import java.util.stream.IntStream;

/**
 * File Name: Example2.java
 * Entity: Example2
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example2 {
	// String Buffer Instance Methods Demo

	public static void main(String[] args)
	{
		// Example: How Insert Or Build String Object Step By Step
		StringBuffer sb = new StringBuffer("Hello");
		
		// Understanding The Append( ) Method
		sb.append("#");
		sb.append("S2P");
		sb.append("#");
		sb.append("Students");
		
		System.out.println("StringBuffer1 Content : ");
	
		// Adding White Spaces Between Each Words
		sb = new StringBuffer("StringBuffer");
		
		sb.append(" "); // Adding White Space
		sb.append("Made");
		sb.append(" "); // Adding White Space
		sb.append("Easy");
		
		System.out.println("StringBuffer Content : " + sb);
		
	}
}
