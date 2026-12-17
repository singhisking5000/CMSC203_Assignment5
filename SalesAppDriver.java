
/*
 * Class: CMSC203 
 * Instructor: Dr. Aygun
 * Description: Alternative way to use the SalesFileIO and SalesDataUtility classes without the FX app.
 * 				Takes in user input from the console to read a file provided, and write to a file, which 
 * 				is created if not already, or written to if already created.
 * Due: 11/16/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Jamshed S. Kalsi
*/


import java.util.Scanner;

public class SalesAppDriver {
	public static void main(String[] args) {
		SalesDataUtility util = new SalesDataUtility();
		SalesFileIO fileIO = new SalesFileIO();
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter the name of the file to read: ");
		try {
			double[][] data = SalesFileIO.readSalesData(input.nextLine().trim());
			System.out.println("Please enter the name of the file to write to: ");
			fileIO.writeSummary(input.nextLine().trim(), data);
			System.out.println("Successfully wrote the following...");
			
			System.out.print(String.format("Total sales: %.2f%n", util.getTotal(data)));
			System.out.print(String.format("Average sale: %.2f%n", util.getTotal(data)));
			for(int i = 0; i < data.length; i++) {
				System.out.print(String.format("Row %d total: %.2f%n", i, util.getRowTotal(data, i)));
			}
			
			int count = data[0].length;
			for(int i = 1; i < data.length; i++) {
				if (data[i].length < count) {
					count = data[i].length;
				}
			}
			
			for(int i = 0; i < count; i++) {
				System.out.print(String.format("Column %d total: %.2f%n", i, util.getColumnTotal(data, i)));
			}
			
		} catch (Exception e) {
			System.out.println("ERR - An error occured trying to access this file: " + e.getClass().getName());
			e.printStackTrace();
		}
	}
}
