package assignment3;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class program5 {

	public static void main(String[] args) {
		
		

		    

		        // Construct a LinkedList containing names of colours
		        LinkedList<String> colours = new LinkedList<>();
		        colours.add("red");
		        colours.add("blue");
		        colours.add("yellow");
		        colours.add("orange");

		        System.out.println("Original List: " + colours);

		        // i. Display the contents of the List using an Iterator
		        System.out.println("\nDisplaying contents using Iterator:");
		        Iterator<String> iterator = colours.iterator();
		        while (iterator.hasNext()) {
		            System.out.println(iterator.next());
		        }

		        // ii. Display the contents of the List in reverse order using a ListIterator
		        System.out.println("\nDisplaying contents in reverse using ListIterator:");
		        ListIterator<String> listIterator = colours.listIterator(colours.size()); // Start from the end
		        while (listIterator.hasPrevious()) {
		            System.out.println(listIterator.previous());
		        }

		        // iii. Create another list containing pink and green. Insert the elements of this list between blue and yellow.
		        LinkedList<String> newColours = new LinkedList<>();
		        newColours.add("pink");
		        newColours.add("green");

		        int indexOfYellow = colours.indexOf("yellow"); // Find the index of "yellow"
		        if (indexOfYellow != -1) {
		            colours.addAll(indexOfYellow, newColours); // Insert newColours at the index of "yellow"
		        }

		        System.out.println("\nList after inserting pink and green: " + colours);
		    }
		

}
