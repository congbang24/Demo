package menu;

import java.time.LocalDate;
import java.util.List;

import model.Gender;
import model.Student;
import service.StudentService;
import util.Input;
import util.Validator;

public class StudentMenu {

    private StudentService service = new StudentService();

    public void showMenu() {

        while (true) {

            System.out.println();
            System.out.println("========== STUDENT MANAGEMENT ==========");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Sửa sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Sắp xếp");
            System.out.println("7. Thống kê");
            System.out.println("0. Thoát");

            int choice = Input.inputInt("Chọn: ");

            switch (choice) {

                case 1:
                    displayStudents();
                    break;

                case 2:
                    addStudent();
                    break;

                case 0:
                    System.out.println("Tạm biệt!");
                    return;

                default:
                    System.out.println("Chức năng đang phát triển.");

            }

        }

    }

    private void displayStudents() {

        List<Student> students = service.getAllStudents();

        if (students.isEmpty()) {

            System.out.println("Danh sách rỗng.");

            return;

        }

        System.out.printf("%-3s %-8s %-20s %-8s %-12s %-12s %-25s %-15s %-5s%n",
                "ID",
                "Code",
                "Họ tên",
                "GT",
                "Ngày sinh",
                "SĐT",
                "Email",
                "Địa chỉ",
                "GPA");

        for (Student student : students) {

            System.out.println(student);

        }

    }

    private void addStudent() {

        String fullName = Input.inputString("Họ tên: ");

        Gender gender;

        while (true) {

            String g = Input.inputString("Giới tính (MALE/FEMALE/OTHER): ").toUpperCase();

            try {

                gender = Gender.valueOf(g);

                break;

            } catch (Exception e) {

                System.out.println("Giới tính không hợp lệ.");

            }

        }

        LocalDate birthday = LocalDate.parse(
                Input.inputString("Ngày sinh (yyyy-MM-dd): "));

        String phone;

        while (true) {

            phone = Input.inputString("SĐT: ");

            if (Validator.isValidPhone(phone))
                break;

            System.out.println("Sai định dạng.");

        }

        String email;

        while (true) {

            email = Input.inputString("Email: ");

            if (Validator.isValidEmail(email))
                break;

            System.out.println("Sai định dạng.");

        }

        String address = Input.inputString("Địa chỉ: ");

        double gpa;

        while (true) {

            gpa = Input.inputDouble("GPA: ");

            if (Validator.isValidGPA(gpa))
                break;

            System.out.println("GPA từ 0 đến 10.");

        }

        Student student = new Student();

        student.setFullName(fullName);
        student.setGender(gender);
        student.setBirthday(birthday);
        student.setPhone(phone);
        student.setEmail(email);
        student.setAddress(address);
        student.setGpa(gpa);

        service.addStudent(student);

        System.out.println("Đã thêm thành công!");

    }

}