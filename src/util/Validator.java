package util;

public class Validator {

    private Validator() {
    }

    public static boolean isValidEmail(String email) {

        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    }

    public static boolean isValidPhone(String phone) {

        return phone.matches("^0\\d{9}$");

    }

    public static boolean isValidGPA(double gpa) {

        return gpa >= 0 && gpa <= 10;

    }

}