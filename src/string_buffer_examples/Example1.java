package string_buffer_examples;

/**
 * File Name: Example1.java
 * Entity: Example1
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example1
{
	public static void main(String[] args){
		
		// How To Create StringBuffer Objects Using various Constructors
		
		// 1. Using Default Constructor : Creating Empty String Buffer
		StringBuffer sBuffer1 = new StringBuffer();
		System.out.println(sBuffer1);
		
		// 2. Using Constructor With Specified Capacity
		int nCapacity = 104;
		StringBuffer sBuffer2 = new StringBuffer(nCapacity);
		System.out.println(sBuffer2);
		
		// 3. Using Constructor With String Object
		String sTagline = "Java Means S2P";
		StringBuffer sBuffer3 = new StringBuffer(sTagline);
		System.out.println(sBuffer3);
		
	}
}