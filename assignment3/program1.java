package assignment3;
import java.util.Scanner;
import java.util.TreeSet;
public class program1 {

	public static void main(String[] args) {
		

		
		  
		        Scanner scanner = new Scanner(System.in);
		        TreeSet<Integer> uniqueNumbers = new TreeSet<>();

		        System.out.print("Enter the number of integers (n): ");
		        int n = scanner.nextInt();

		        System.out.println("Enter " + n + " integers:");
		        for (int i = 0; i < n; i++) {
		            System.out.print("Enter integer " + (i + 1) + ": ");
		            int num = scanner.nextInt();
		            uniqueNumbers.add(num); // Adds the number, handles duplicates automatically
		        }

		        System.out.println("\nNumbers in sorted order (duplicates removed):");
		        System.out.println(uniqueNumbers);

		        System.out.print("\nEnter an element to search for: ");
		        int searchElement = scanner.nextInt();

		        // Search for the element using the contains method
		        if (uniqueNumbers.contains(searchElement)) {
		            System.out.println(searchElement + " is found in the collection.");
		        } else {
		            System.out.println(searchElement + " is not found in the collection.");
		        }

		        scanner.close();
		    }
		

	}


