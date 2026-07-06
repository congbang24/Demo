package model;

import java.time.LocalDate;

public class Student {

    private int id;
    private String studentCode;
    private String fullName;
    private Gender gender;
    private LocalDate birthday;
    private String phone;
    private String email;
    private String address;
    private double gpa;

    public Student() {
    }

    public Student(int id, String studentCode, String fullName,
                   Gender gender, LocalDate birthday,
                   String phone, String email,
                   String address, double gpa) {
        this.id = id;
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.gender = gender;
        this.birthday = birthday;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    
    @Override
    public String toString() {
        return String.format(
                "%-3d %-8s %-20s %-8s %-12s %-12s %-25s %-15s %.2f",
                id,
                studentCode,
                fullName,
                gender,
                birthday,
                phone,
                email,
                address,
                gpa
        );
    }

    public String toCSV() {
        return id + ","
                + studentCode + ","
                + fullName + ","
                + gender + ","
                + birthday + ","
                + phone + ","
                + email + ","
                + address + ","
                + gpa;
    }

    public static Student fromCSV(String line) {

        String[] data = line.split(",");

        return new Student(
                Integer.parseInt(data[0]),
                data[1],
                data[2],
                Gender.valueOf(data[3]),
                LocalDate.parse(data[4]),
                data[5],
                data[6],
                data[7],
                Double.parseDouble(data[8])
        );
    }
    
}