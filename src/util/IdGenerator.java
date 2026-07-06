package util;

import java.util.List;

import model.Student;

public class IdGenerator {

    private IdGenerator() {
    }

    public static String nextStudentCode(List<Student> students) {

        int max = 0;

        for (Student student : students) {

            String code = student.getStudentCode();

            if (code != null && code.startsWith("SV")) {

                int number = Integer.parseInt(code.substring(2));

                if (number > max) {

                    max = number;

                }

            }

        }

        return String.format("SV%03d", max + 1);

    }

}