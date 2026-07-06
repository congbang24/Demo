package dao;

import model.Student;
import util.FilePath;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class StudentDAO implements DAO<Student> {

    private final List<Student> students;

    public StudentDAO() {
        students = loadData();
    }

    private List<Student> loadData() {

        List<Student> list = new ArrayList<>();

        List<String> lines = FileUtil.read(FilePath.STUDENT_FILE);

        if (lines.size() <= 1) {
            return list;
        }

        for (int i = 1; i < lines.size(); i++) {

            list.add(Student.fromCSV(lines.get(i)));

        }

        return list;

    }

    private void saveData() {

        List<String> lines = new ArrayList<>();

        lines.add("id,studentCode,fullName,gender,birthday,phone,email,address,gpa");

        for (Student student : students) {

            lines.add(student.toCSV());

        }

        FileUtil.write(FilePath.STUDENT_FILE, lines);

    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public Student findById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {

                return student;

            }

        }

        return null;

    }

    @Override
    public void save(Student student) {

        students.add(student);

        saveData();

    }

    @Override
    public void update(Student student) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == student.getId()) {

                students.set(i, student);

                saveData();

                return;

            }

        }

    }

    @Override
    public void delete(int id) {

        Student student = findById(id);

        if (student != null) {

            students.remove(student);

            saveData();

        }

    }

}