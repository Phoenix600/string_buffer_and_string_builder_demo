package string_buffer_examples;

/**
 * File Name: Example8.java
 * Entity: Example8
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example8
{
	// Reversing The Character Sequence Using Reverse( ) Method
	public static void main(String[] args)
	{
		// Example: How To Reverse The Character Sequence
		StringBuffer sb1 = new StringBuffer("ABCDEFGH");
		System.out.println("Before Reversing StringBuffer : " + sb1);
		
		// Understanding The Reverse() Method: Reverse The Character Sequence
		sb1.reverse();
		System.out.println("After Reversing StringBuffer : " + sb1);
		
		// Example: Reverse String Object
		String str = "Java Means S2P";
		System.out.println("String Before Reversing " + str);
		
		StringBuffer sb2 = new StringBuffer(str);
		sb2.reverse();
		
		// Converting The StringBuffer Object Into Immutable String Object
		str = sb2.toString();
		System.out.println("Reversed String : " + str);
		
	}
	
	
}
