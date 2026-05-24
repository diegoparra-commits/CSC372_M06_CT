import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create an ArrayList to store 10 student objects
        ArrayList<Student> students = new ArrayList<>();

        // Add 10 students
        students.add(new Student(105, "Diego Parra", "Zion, IL"));
        students.add(new Student(101, "Arianna Martinez", "Zion, IL"));
        students.add(new Student(108, "Tony Ricardo", "Chicago, IL"));
        students.add(new Student(102, "Erika Ricardo", "Zion, IL"));
        students.add(new Student(109, "Marcus Johnson", "Gurnee, IL"));
        students.add(new Student(103, "Sarah Connor", "Kenosha, WI"));
        students.add(new Student(110, "David Smith", "Evanston, IL"));
        students.add(new Student(104, "Jessica Alba", "Waukegan, IL"));
        students.add(new Student(107, "Charlie Brown", "Milwaukee, WI"));
        students.add(new Student(106, "Diana Prince", "Pleasant Prairie, WI"));

        System.out.println("--- Original Unsorted List ---");
        printList(students);

        System.out.println("\n--- Sorted by Name (Selection Sort) ---");
        SelectionSorter.sort(students, new NameComparator());
        printList(students);

        System.out.println("\n--- Sorted by Roll Number (Selection Sort) ---");
        SelectionSorter.sort(students, new RollnoComparator());
        printList(students);
    }

    // Helper method to print the list
    public static void printList(ArrayList<Student> list) {
        for (Student s : list) {
            System.out.println(s);
        }
    }
}