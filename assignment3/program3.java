package assignment3;
import java.util.Scanner;
public class program3 {
		class NumberIsZeroException extends Exception {
		    public NumberIsZeroException(String message) {
		        super(message);
		    }
		}
		    public static boolean isPrime(int num) {
		        if (num <= 1) {
		            return false;
		        }
		        for (int i = 2; i * i <= num; i++) { 
		            if (num % i == 0) {
		                return false;
		            }
		        }
		        return true;
		    }

		    public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);

		        try {
		            System.out.print("Enter a number: ");
		            int number = scanner.nextInt();

		            if (number == 0) {
		               
		            } else {
		                if (isPrime(number)) {
		                    System.out.println(number + " is a prime number.");
		                } else {
		                    System.out.println(number + " is not a prime number.");
		                }
		            }
		        } catch (java.util.InputMismatchException e) {
		            System.err.println("Error: Invalid input. Please enter an integer.");
		        } finally {
		            scanner.close();
		        }
		    }
		    }


