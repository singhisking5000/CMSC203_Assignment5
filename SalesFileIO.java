/*
 * Class: CMSC203 
 * Instructor: Dr. Aygun
 * Description: A utility class that allows you to easily access and process contents of a very specific file, as well
 * 				as write to a specific file. Reads a file that is provided and returns it as a 2d jagged array. Also 
 *				writes the main information of that data to a specified output file.
 * Due: 11/16/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Jamshed S. Kalsi
*/

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class SalesFileIO {
	public static double[][] readSalesData(String filename) throws FileNotFoundException, NumberFormatException{
		ArrayList<String> rows = new ArrayList<String>();
		Scanner reader = new Scanner(new File(filename));
		
		while(reader.hasNextLine()) {
			String line = reader.nextLine();
			if(!line.isEmpty()) {
				rows.add(line); // the full line, 123.0 45.0 6.0, so we need to split it later
			}
		}
		
		double[][] data = new double[rows.size()][];
		
		for (int i = 0; i < data.length; i++) {
			String[] row = rows.get(i).split(" ");
			
			data[i] = new double[row.length];
			for(int j = 0; j < data[i].length; j++) {
				data[i][j] = Double.parseDouble(row[j]);
			}
		}
		
		reader.close();
		return data;
	}
	
	public static void writeSummary(String filename, double[][] data) throws IOException {
		/*
  			Total sales: 1322.10
			Average sale: 146.90
			Row 0 total: 451.25
			Row 1 total: 170.00
			Row 2 total: 700.85
			Column 0 total: 400.60
			Column 1 total: 421.25
		 */
		System.out.println(new File("sales_summary.txt").getAbsolutePath());
		SalesDataUtility utility = new SalesDataUtility();
		PrintWriter writer = new PrintWriter(new File(filename));
		
		writer.print(String.format("Total sales: %.2f%n", utility.getTotal(data)));
		writer.print(String.format("Average sale: %.2f%n", utility.getTotal(data)));
		for(int i = 0; i < data.length; i++) {
			writer.print(String.format("Row %d total: %.2f%n", i, utility.getRowTotal(data, i)));
		}
		
		//find the smallest col count
		int count = data[0].length;
		for(int i = 1; i < data.length; i++) {
			if (data[i].length < count) {
				count = data[i].length;
			}
		}
		
		for(int i = 0; i < count; i++) {
			writer.print(String.format("Column %d total: %.2f%n", i, utility.getColumnTotal(data, i)));
		}
		
		writer.close();
	}
}
