package string_buffer_examples;

/**
 * File Name: Example10.java
 * Entity: Example10
 * Package: string_buffer_examples
 * Author: S2P_Edutech_Trainer
 * Date: 25/10/25
 * Description:
 */

public class Example10
{
	public static void main(String[] args) {
		
		// Generating Sub-String By Specifying Starting Point Only
		String str = "JavaIsFunnyLanguage";
		
		StringBuffer sb1 = new StringBuffer(str);
		
		String subString1 = sb1.substring(0);
		System.out.println("SubString1 From 0-N : " + subString1);
		
		String subString2 = sb1.substring(1);
		System.out.println("SubString2 From 1-N : " + subString2);
		
		String subString3 = sb1.substring(2);
		System.out.println("SubString3 From 2-N : " + subString3);
		
		// Generating Sub-String By Specifying Both Starting Point And Ending Point
		String subString4 = sb1.substring(0,4);
		System.out.println("SubString4 From 0-4 : " + subString4);
		
		String subString5 = sb1.substring(1,6);
		System.out.println("subString From 1-6 : " + subString5);
		
		String subString6 = sb1.substring(0,0); // Empty SubString Is Also A SubString
		System.out.println("subString From 0-0 : " + subString6);
		
		
		// Generating All SubString
		StringBuffer sb2 = new StringBuffer("CodeKing");
		String sSubString = null;
		int startingPoint;
		int endingPoint;
		
		for(int i=0; i < sb2.length(); i++)
		{
			startingPoint = i;
			
			for(int j=i; j< sb2.length(); j++)
			{
				endingPoint = j+1;
				sSubString = sb2.substring(startingPoint,endingPoint+1);
				System.out.println(sSubString);
				
			}
		}
		
	}
}
