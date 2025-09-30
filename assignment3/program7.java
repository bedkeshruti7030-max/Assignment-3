package assignment3;
import java.io.*;
import java.util.Scanner;

public class program7 {

	private static final String FILENAME = null;

	public static void main(String[] args) {
		

		

		    Scanner scanner = new Scanner(System.in);

		        // Accept customer details and write to file
		        writeCustomerData(scanner);

		        // Display customer details from file
		        readCustomerData();

		        scanner.close();
		    }

		    private static void writeCustomerData(Scanner scanner) {
		        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(FILENAME))) {
		            System.out.print("Enter the number of customers: ");
		            int n = scanner.nextInt();
		            scanner.nextLine(); // Consume newline

		            dos.writeInt(n); // Write the number of customers first

		            for (int i = 0; i < n; i++) {
		                System.out.println("\nEnter details for Customer " + (i + 1) + ":");
		                System.out.print("Customer ID: ");
		                int c_id = scanner.nextInt();
		                scanner.nextLine(); // Consume newline

		                System.out.print("Customer Name: ");
		                String cname = scanner.nextLine();

		                System.out.print("Address: ");
		                String address = scanner.nextLine();

		                System.out.print("Mobile No: ");
		                String mobile_no = scanner.nextLine();

		                dos.writeInt(c_id);
		                dos.writeUTF(cname);
		                dos.writeUTF(address);
		                dos.writeUTF(mobile_no);
		            }
		            System.out.println("\nCustomer data written to " + FILENAME + " successfully.");
		        } catch (IOException e) {
		            System.err.println("Error writing customer data: " + e.getMessage());
		        }
		    }

		    private static void readCustomerData() {
		        System.out.println("\n--- Displaying Customer Details from File ---");
		        try (DataInputStream dis = new DataInputStream(new FileInputStream(FILENAME))) {
		            int n = dis.readInt(); // Read the number of customers

		            for (int i = 0; i < n; i++) {
		                int c_id = dis.readInt();
		                String cname = dis.readUTF();
		                String address = dis.readUTF();
		                String mobile_no = dis.readUTF();

		                System.out.println("\nCustomer " + (i + 1) + ":");
		                System.out.println("ID: " + c_id);
		                System.out.println("Name: " + cname);
		                System.out.println("Address: " + address);
		            }
		        } catch (EOFException e) {
		            System.out.println("End of file reached.");
		        } catch (FileNotFoundException e) {
		            System.err.println("File not found: " + FILENAME);
		        } catch (IOException e) {
		            System.err.println("Error reading customer data: " + e.getMessage());
		        }
		    }
		
	}


