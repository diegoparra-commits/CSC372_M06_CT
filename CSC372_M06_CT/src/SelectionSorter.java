import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSorter {
    
    // Accepts the ArrayList and the specific Comparator being applied
    public static void sort(ArrayList<Student> list, Comparator<Student> comparator) {
        int n = list.size();
        
        for (int i = 0; i < n - 1; i++) {
            // Find the minimum element in the unsorted array
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                // Use the passed comparator to determine order
                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }
            
            // Swap the found minimum element with the first element
            Student temp = list.get(i);
            list.set(i, list.get(minIndex));
            list.set(minIndex, temp);
        }
    }
}