/*
 * Class: CMSC203 
 * Instructor: Dr. Aygun
 * Description: Basic utility class used to process a jagged 2d array for the following things:
 * 					- getTotal - the sum of all elements in the 2d array
 * 					- getAverage - the average value of all elements in the 2d array
 * 					- getRowTotal and getColumnTotal - returns the total for each row and column respectfully
 * 					- getHighestInRow - returns the highest found value in that row
 * 					- getLowestInRow - returns the lowest value found in that row
 * 					- getHighestInArray - returns the highest value found entirely
 * 					- getLowestInArray - returns the smallest value found entirely
 * Due: 11/16/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Jamshed S. Kalsi
*/

public class SalesDataUtility {
	
	public static double getTotal(double[][] data) {
		double total = 0;
		
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				total += data[i][j];
			}
		}
		
		return total;
	}
	
	public static double getAverage(double[][] data) {
		double total = 0;
		int itemCount = 0;
		
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				total += data[i][j];
				itemCount++;
			}
		}
		
		return (total / itemCount);
	}
	
	public static double getRowTotal(double[][] data, int row) {
		double sum = 0;
		
		for (int i = 0; i < data[row].length; i++) {
			sum += data[row][i];
		}
		
		return sum;
	}
	
	public static double getColumnTotal(double[][] data, int col) {
		double sum = 0;
		
		for(int i = 0; i < data.length; i++) {
			if(data[i].length > col) {
				sum += data[i][col];
			}
		}
		
		return sum;
	}
	
	public static double getHighestInRow(double[][] data, int row) {
		double currentHighest = data[row][0];
		
		for (int i = 1; i < data[row].length; i++) {
			if(data[row][i] > currentHighest) {
				currentHighest = data[row][i];
			}
		}
		
		return currentHighest;
	}
	
	public static double getLowestInRow(double[][] data, int row) {
		double currentLowest = data[row][0];
		
		for (int i = 1; i < data[row].length; i++) {
			if(data[row][i] < currentLowest) {
				currentLowest = data[row][i];
			}
		}
		
		return currentLowest;
	}
	
	public static double getHighestInArray(double[][] data) {
		double currentHighest = data[0][0];
		
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				if (data[i][j] > currentHighest) {
					currentHighest = data[i][j];
				}
			}
		}
		
		return currentHighest;
	}
	
	public static double getLowestInArray(double[][] data) {
		double currentLowest = data[0][0];
		
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				if (data[i][j] < currentLowest) {
					currentLowest = data[i][j];
				}
			}
		}
		
		return currentLowest;
	}
	
}
 