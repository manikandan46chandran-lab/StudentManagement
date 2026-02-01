package studentManagement;
import exceptions.DuplicateStudentException;
import exceptions.InvalidInputException;
import exceptions.StudentNotFoundException;

import java.util.Collection;

public class StudentService {

    private final StudentRepository repository = new StudentRepository();

    public void addStudent(int id, String name, int age, double marks)
            throws InvalidInputException, DuplicateStudentException,  StudentNotFoundException {

        // Name validation
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Student name cannot be empty");
        }

        if (name.length() > 50) {
            throw new InvalidInputException("Student name must less than 50 characters");
        }

        if (!name.matches("[A-Za-z ]+")) {
            throw new InvalidInputException("Student name  not contain any numbers or special characters");
        }

        // Age & marks validation
        if (age <= 0 || age > 120) {
            throw new InvalidInputException("Invalid age");
        }

        if (marks < 0 || marks > 100) {
            throw new InvalidInputException("Marks must be between 0 and 100");
        }

        Student student = new Student(id, name.trim(), age, marks);
        repository.save(student);
    }

    public void showAllStudents() {

        Collection<Student> students = repository.findAll();

        if (students.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        System.out.println("---- Student List ----");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public Student getStudent(int id) throws StudentNotFoundException {
        return repository.findById(id);
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        repository.delete(id);
    }

}