package string_buffer_examples;

/**
 * File Name: Example3.java
 * Entity: Example3
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example3
{
	// Understanding The Length() Method From StringBuffer
	public static void main(String[] args)
	{
		StringBuffer buffer1 = new StringBuffer();
		
		int length = buffer1.length();
		System.out.println("Length Of Buffer1 : " + length);
		
		StringBuffer buffer2 = new StringBuffer(100);
		length = buffer2.length();
		System.out.println("Length Of Buffer2 : " + length);
		
		StringBuffer buffer3 = new StringBuffer("Welcome To S2P");
		length = buffer3.length();
		System.out.println("Length Of Buffer3 : " + length);
		
	}
}
