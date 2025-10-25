package string_buffer_examples;

/**
 * File Name: Example9.java
 * Entity: Example9
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example9
{
	// Understanding The setLength() Method
	public static void main(String[] args)
	{
		StringBuffer sb1 = new StringBuffer("This Is Some Random Data");
		
		System.out.println("Length Of Sb1 : " + sb1.length());
		String sData = sb1.toString();  // Converting The StringBuffer To String
		System.out.println("String With Original Length : " + sData);
		
		int newLength = 20;
		sb1.setLength(newLength);
		sData = sb1.toString();  // Converting The StringBuffer To String
		System.out.println("After Setting Length String Becomes : " + sData);
	}
}
