import java.util.Comparator;

public class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        // Compares strings alphabetically, ignoring case differences
        return s1.name.compareToIgnoreCase(s2.name);
    }
}