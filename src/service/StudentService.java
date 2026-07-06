package service;

import dao.StudentDAO;
import model.Student;
import util.IdGenerator;

import java.util.List;

public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService() {
        studentDAO = new StudentDAO();
    }

    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    public Student getStudentById(int id) {
        return studentDAO.findById(id);
    }

    public void addStudent(Student student) {

        List<Student> students = studentDAO.findAll();

        student.setId(students.size() + 1);
        student.setStudentCode(IdGenerator.nextStudentCode(students));

        studentDAO.save(student);

    }

    public void updateStudent(Student student) {
        studentDAO.update(student);
    }

    public void deleteStudent(int id) {
        studentDAO.delete(id);
    }

}