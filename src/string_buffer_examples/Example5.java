package string_buffer_examples;

/**
 * File Name: Example5.java
 * Entity: Example5
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example5
{
	// Understanding The Insert( ) Method And Performing Character Index-Based Operations
	public static void main(String[] args)
	{
		// Example: How To Insert The Character Sequence At Particular Position Or At Specified Index
		StringBuffer sb1 = new StringBuffer("All Are Monkeys");
		
		sb1.insert(3, " Programmers");
		System.out.println(sb1);
		
		StringBuffer sb2 = new StringBuffer("12456");
		///  Inserting At Specific Position
		sb2.insert(2,3);
		System.out.println(sb2);
		
		///  Inserting At End Of StringBuffer
		sb2.insert(sb2.length()-1, 7);
		System.out.println(sb2);
		
		///  Inserting Data In Middle
		int middleIndex = (sb2.length() -1)/2;
		sb2.insert(middleIndex,"_MIDDLE_");
		System.out.println(sb2);
		
		///  Inserting Data In The Beginning
		sb2.insert(0,'0');
		System.out.println(sb2);
		
		/// Example: Accessing Character At Particular Position
		StringBuffer sb3 = new StringBuffer("What You Think You Become");
		
		char character =  sb3.charAt(0); // Character At Beginning Of Character Sequence
		System.out.println("Char At Index 0 : " + character);
		
		character = sb3.charAt(3); // Character At Specific Position
		System.out.println("Char At Index 3 : " + character);
		
		middleIndex = (sb3.length() - 1) / 2;
		character = sb3.charAt(middleIndex); // Accessing The Middle Character Present Inside The StringBuffer Character Sequence
		System.out.println("Character At Middle : " + character);
		
		character = sb3.charAt(sb3.length() -1 ); // Character At End Of Character Sequence
		System.out.println("Character At End : " + character);
		
		///  Example: Deleting The Characters At Particular Position
		StringBuffer sb4 = new StringBuffer("Mrs. Cook Cooked The Apple");
		System.out.println("SB Before Deleting The Character At Position 2");
		System.out.println(sb4);
		
		sb4.deleteCharAt(2);
		System.out.println("SB After Deleting The Character At Position 2");
		System.out.println(sb4);
		
		// Example: How To Delete Character Sequence With Range
		StringBuffer sb5 = new StringBuffer("0123456789");
		System.out.println("Before Deleting Characters From StringBuffer : " + sb5);
		
		sb5.delete(0,4);
		System.out.println("Deleting The Characters Inside StringBuffer From Starting Point To EndingPoint");
		System.out.println(sb5);
		
		///  Example: Setting The Value Of Existing Characters With Index
		StringBuffer sb6 = new StringBuffer("cOdE");
		System.out.println("SB Before Using The SetCharAt( ) Method : ");
		System.out.println(sb6);
		
		sb6.setCharAt(1,'o');
		sb6.setCharAt(3,'e');

		System.out.println("SB After Using The SetCharAt( ) Method : ");
		System.out.println(sb6);
		
	}
}
