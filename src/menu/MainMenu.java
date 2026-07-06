package menu;

public class MainMenu {

    public void start() {

        System.out.println("==================================");
        System.out.println("      STUDENT MANAGEMENT");
        System.out.println("==================================");

        StudentMenu studentMenu = new StudentMenu();

        studentMenu.showMenu();

    }

}