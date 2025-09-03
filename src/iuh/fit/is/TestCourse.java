package iuh.fit.is;

import java.util.Scanner;

/**
 * Test class for CourseList with menu options for user interaction.
 *
 * <p>Created on: 02-Sep-2025</p>
 *
 * @author Le Truong My Hoa
 * @version 1.1
 */
public class TestCourse {

    /**
     * Constructs a TestCourse instance.
     */
    public TestCourse() {
        // No initialization needed
    }

    /**
     * Main method to run the course management menu.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList list = new CourseList();

        while (true) {
            System.out.println("\n==== COURSE MENU ====");
            System.out.println("1. Add course");
            System.out.println("2. Remove course");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Title");
            System.out.println("5. Search by Department");
            System.out.println("6. Find max credit course");
            System.out.println("7. Sort by title");
            System.out.println("8. Display all");
            System.out.println("9. Find department with most courses"); // <<< thêm menu mới
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    try {
                        System.out.print("ID: ");
                        String id = sc.nextLine();
                        System.out.print("Title: ");
                        String title = sc.nextLine();
                        System.out.print("Credit: ");
                        int credit = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Department: ");
                        String dept = sc.nextLine();
                        Course c = new Course(id, title, credit, dept);
                        list.addCourse(c);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 2 -> {
                    System.out.print("Enter ID to remove: ");
                    String id = sc.nextLine();
                    System.out.println(list.removeCourse(id) ? "Removed!" : "Not found!");
                }
                case 3 -> {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.println(list.searchCourse(id));
                }
                case 4 -> {
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    list.searchByTitle(title).forEach(System.out::println);
                }
                case 5 -> {
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();
                    list.searchByDepartment(dept).forEach(System.out::println);
                }
                case 6 -> System.out.println("Max credit: " + list.findMaxCreditCourse());
                case 7 -> {
                    list.sortByTitle();
                    System.out.println("Sorted by title!");
                }
                case 8 -> list.displayAll();
                case 9 -> { // <<< chức năng mới
                    String dept = list.findDepartmentWithMostCourses();
                    if (dept == null) {
                        System.out.println("No courses available.");
                    } else {
                        System.out.println("Department with most courses: " + dept);
                    }
                }
                case 0 -> {
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
