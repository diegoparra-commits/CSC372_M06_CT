public class Student {
    int rollno;
    String name;
    String address;

    // Constructor
    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    // Overriding toString() to print the student details easily
    @Override
    public String toString() {
        return "Roll No: " + rollno + "\t Name: " + name + "\t Address: " + address;
    }
}