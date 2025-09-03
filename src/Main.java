package iuh.fit.is;

/**
 * Entry point of the application.
 *
 * <p>This class contains the main method to launch the program.</p>
 *
 * @author Le Truong My Hoa
 * @version 1.0
 */
public class Main {

    /**
     * Constructs a Main instance.
     */
    public Main() {
        // No initialization needed
    }

    /**
     * Main method to start the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("Welcome to the Course Management System!");
        TestCourse.main(args); // Gọi menu chính từ TestCourse
    }
}