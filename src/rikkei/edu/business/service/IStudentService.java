package rikkei.edu.business.service;

import rikkei.edu.model.Student;

import java.util.List;

public interface IStudentService {
    List<Student> getAllStudents();
    Student findById(String id);
    boolean addNewStudent(Student s);
    boolean updateStudent(Student s);
    boolean deleteStudent(String id);
}
