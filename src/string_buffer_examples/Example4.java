package string_buffer_examples;

/**
 * File Name: Example4.java
 * Entity: Example4
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example4
{
	/// Understanding The Capacity() Method
	/// The total allocated capacity can be found by the capacity( ) method.
	public static void main(String[] args)
	{
		// Example: How Appending The Sequence Of Characters Affects The Capacity
		StringBuffer buffer1 = new StringBuffer();
		
		// Capacity( ) returns the allocated size for the character sequence
		int capacity = buffer1.capacity();
		System.out.println("Capacity Of Buffer1 : " + capacity);
		
		StringBuffer buffer2 = new StringBuffer(100);
		capacity = buffer2.capacity();
		System.out.println("Capacity Of Buffer2 : " + capacity);
		
		StringBuffer buffer3 = new StringBuffer("Welcome To S2P");
		capacity = buffer3.capacity();
		System.out.println("Capacity Of Buffer3 : " + capacity);
		
		// Understanding The Working Of Capacity() Method
		// capacity() method of the StringBuffer class returns the current capacity of the buffer. The default capacity of
		// the buffer is 16. If the number of characters increases from its current capacity, it increases the
		// capacity by (oldcapacity*2)+2.
		// For example, if the current capacity is 16, it will be (16*2)+2=34.
		StringBuffer sb = new StringBuffer();
		capacity = sb.capacity();
		System.out.println("Default Capacity Of StringBuffer Instance : " + capacity);
		
		sb.append("Hello, People ");
		capacity = sb.capacity();
		System.out.println("New Capacity Of StringBuffer Instance : " + capacity);
		
		sb.append(" Java Is Awesome Language");
		capacity = sb.capacity();
		System.out.println("New Capacity Of StringBuffer Instance : " + capacity);
		
		// Example: How To Set The Minimum Capacity Of StringBuffer Character Sequence
		sb = new StringBuffer();
		int defaultCapacity = sb.capacity();
		System.out.println("Default Capacity Of StringBuffer : " + defaultCapacity);
		
		// Setting The Minimum Capacity Of StringBuffer
		int minCapacity = 56;
		sb.ensureCapacity(minCapacity);
		int newCapacity = sb.capacity();
		System.out.println("Ensuring The Capacity Of StringBuffer To : " + newCapacity);
		
	}
}
