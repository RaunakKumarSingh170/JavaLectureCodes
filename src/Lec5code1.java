class Student {
        String name;
        int rollNumber;
        int marks;

        // Method to display details
        void displayDetails() {
            System.out.println("Name: " + name);
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Marks: " + marks);
            System.out.println("-------------------------");
        }
    }

    public class Lec5code1 {
        public static void main(String[] args) {

            // Creating student 1
            Student s1 = new Student();
            s1.name = "Aman";
            s1.rollNumber = 101;
            s1.marks = 85;

            // Creating student 2
            Student s2 = new Student();
            s2.name = "Sneha";
            s2.rollNumber = 102;
            s2.marks = 92;

            // Creating student 3
            Student s3 = new Student();
            s3.name = "Rohit";
            s3.rollNumber = 103;
            s3.marks = 78;

            // Display all student details
            s1.displayDetails();
            s2.displayDetails();
            s3.displayDetails();
        }
    }