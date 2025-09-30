package assignment3;
import java.util.Hashtable;
import java.util.Map;
import java.util.Scanner;
public class program2 {

	public static void main(String[] args) {
		

		
		    
		        // Create a Hashtable to store Employee Name (String) and Salary (Double)
		        Hashtable<String, Double> employeeSalaries = new Hashtable<>();

		        // Add employee data to the Hashtable
		        employeeSalaries.put("Alice", 75000.00);
		        employeeSalaries.put("Bob", 62000.50);
		        employeeSalaries.put("Charlie", 88000.75);
		        employeeSalaries.put("David", 55000.00);

		        // Display the details of the Hashtable
		        System.out.println("Employee Salary Details:");
		        for (Map.Entry<String, Double> entry : employeeSalaries.entrySet()) {
		            System.out.println("Employee: " + entry.getKey() + ", Salary: $" + String.format("%.2f", entry.getValue()));
		        }

		        // Search for a specific Employee
		        Scanner scanner = new Scanner(System.in);
		        System.out.print("\nEnter the name of the employee to search for: ");
		        String searchName = scanner.nextLine();

		        if (employeeSalaries.containsKey(searchName)) {
		            Double salary = employeeSalaries.get(searchName);
		            System.out.println(searchName + "'s Salary: $" + String.format("%.2f", salary));
		        } else {
		            System.out.println("Employee '" + searchName + "' not found in the records.");
		        }

		        scanner.close();
		    }
		
	}


