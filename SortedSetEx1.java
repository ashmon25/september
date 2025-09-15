package Collection.Set;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetEx1 {
	public static void main(String[] args) {
		SortedSet<String> ts = new TreeSet<String>();

		ts.add("D");
		ts.add("A");
		ts.add("B");

		//ts.add("A");

		System.out.println(ts);

	// Removing items from TreeSet
		//ts.remove("A");
		System.out.println("Set after removing = " + ts);

	}

}
