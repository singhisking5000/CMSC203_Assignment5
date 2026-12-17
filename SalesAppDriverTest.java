/*
 * Class: CMSC203 
 * Instructor: Dr. Aygun
 * Description: My own test file for the SalesAppDriver class, which would be taking user input.
 * 				Here in this JUnit test, we input custom lines into the console instead to check
 * 				if the information is correct.
 * Due: 11/16/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Jamshed S. Kalsi
*/

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.*;
import org.junit.Before;
import org.junit.After;


public class SalesAppDriverTest {
	private static final String INPUT_PATH = "test_salesdata.txt";
	private static final String OUTPUT_PATH = "test_sales_summary.txt";
	
	private final InputStream in = System.in;
	private final PrintStream originalOut = System.out;
	private ByteArrayOutputStream out;
	
	@Before
	public void captureOutput() {
		out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
	}
	
	@After
	public void restoreStreams() {
		System.setIn(in);
        System.setOut(originalOut);
	}
	
	private String run(String testIn) {
		System.setIn(new ByteArrayInputStream(testIn.getBytes()));
        SalesAppDriver.main(new String[0]);
        return out.toString();
	}
	
	@Test
	public void readsAndWritesCorrect() throws IOException{
		String response = run(INPUT_PATH + "\n" + OUTPUT_PATH);
		
		//The following message is sent when it is ran successfully, so check for it...
		assertTrue(response.contains("Successfully wrote the following..."));
		
		//Checking if it was correctly written is a part of the SalesFileIO Testing
	}
}
