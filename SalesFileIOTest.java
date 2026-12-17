/*
 * Class: CMSC203 
 * Instructor: Dr. Aygun
 * Description: My own test file for both static methods of the SalesFileIO class, which are to read
 * 				and write information to two different files.
 * Due: 11/16/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
 * 
 *  
 * Print your Name here: Jamshed S. Kalsi
*/

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.*;
import org.junit.Before;
import java.util.Scanner;


public class SalesFileIOTest {
	private static final String INPUT_PATH = "test_salesdata.txt";
	private static final String OUTPUT_PATH = "test_sales_summary.txt";
	private static final double[][] expectedData = {{10.0, 20.0, 30.0},
													{45.6, 78.9},
													{10.11, 12.34, 56.78},
													{333.3}};
	
	private SalesFileIO salesIO = new SalesFileIO();
	
	@Before
	public void clearOldOutput() { // delete the old written file so we can check it purely
		new File(OUTPUT_PATH).delete();
	}
	
	public void testReadingData() throws FileNotFoundException {
		assertTrue(equalArray(expectedData, SalesFileIO.readSalesData(INPUT_PATH)));
	}
	
	private boolean equalArray(double[][] arr1, double[][] arr2) {
		// check for one fault before declaring it is wrong
		if(arr1.length != arr2.length) {
			return false;
		} else {
			for (int i = 0; i < arr1.length; i++) {
				if(arr1[i].length != arr2[i].length) {
					return false;
				} else {
					for (int j = 0; j < arr1[i].length; j++) {
						if (arr1[i][j] != arr2[i][j]) {
							return false;
						}
					}
				}
			}
			
			return true;
		}
	}
	
	@Test
	public void testWriteSummary() throws FileNotFoundException, IOException{
		salesIO.writeSummary(OUTPUT_PATH, expectedData);
		Scanner scan = new Scanner(new File(OUTPUT_PATH));
		
		boolean ranCorrectly = false;
		while(scan.hasNextLine())
		{
			String next = scan.nextLine();
			if(next.contains("Column 0 total: 399.01")) {
				ranCorrectly = true;
			}
		}
		
		scan.close();
		assertTrue(ranCorrectly);
	}
}
