package studentManagement;
import exceptions.DuplicateStudentException;
import exceptions.StudentNotFoundException;

import java.util.*;

public class StudentRepository {

    private final Map<Integer, Student> studentMap = new HashMap<>();

    public void save(Student student) throws DuplicateStudentException {
        if (studentMap.containsKey(student.getId())) {
            throw new DuplicateStudentException("Student ID already exists");
        }
        studentMap.put(student.getId(), student);
    }
    public void delete(int id) throws StudentNotFoundException {
        if (!studentMap.containsKey(id)) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }
        studentMap.remove(id);
    }

    public Student findById(int id) throws StudentNotFoundException {
        Student student = studentMap.get(id);

        if (student == null) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }
        return student;
    }

    public Collection<Student> findAll() {
        return studentMap.values();
    }

}
