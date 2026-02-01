import studentManagement.Student;
import studentManagement.StudentService;
import exceptions.StudentNotFoundException;
import exceptions.InvalidInputException;
import exceptions.DuplicateStudentException;
import java.util.Scanner;

public class StudentApplication {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. View All Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            try {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter Name: ");
                        sc.nextLine();
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        service.addStudent(id, name, age, marks);
                        System.out.println("Student added successfully");
                    }

                    case 2 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        Student student = service.getStudent(id);
                        System.out.println(student);
                    }

                    case 3 -> service.showAllStudents();


                    case 4 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        service.deleteStudent(id);
                        System.out.println("Student deleted successfully");
                    }


                    case 5 -> {
                        System.out.println("Exiting...");
                        return;
                    }

                    default -> System.out.println("Invalid choice");
                }

            } catch (InvalidInputException |
                     DuplicateStudentException |
                     StudentNotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Please enter a number for creating a student ID");
                sc.nextLine();
            }
        }
    }
}
