package iuh.fit.is;

import java.util.*;

/**
 * Manages a list of courses with various operations (add, remove, search, sort).
 *
 * <p>Created on: 02-Sep-2025</p>
 *
 * @author Le Truong My Hoa
 * @version 1.1
 */
public class CourseList {
    private List<Course> courses;

    /**
     * Constructs an empty CourseList.
     */
    public CourseList() {
        courses = new ArrayList<>();
    }

    /**
     * Adds a course to the list if its ID does not already exist.
     *
     * @param c the course to add
     * @return true if added successfully, false if ID already exists
     */
    public boolean addCourse(Course c) {
        if (exists(c.getId())) {
            System.out.println("Course ID already exists!");
            return false;
        }
        return courses.add(c);
    }

    /**
     * Checks if a course with the given ID exists.
     *
     * @param id the course ID
     * @return true if exists, false otherwise
     */
    public boolean exists(String id) {
        return courses.stream().anyMatch(c -> c.getId().equalsIgnoreCase(id));
    }

    /**
     * Removes a course by ID.
     *
     * @param id the course ID
     * @return true if removed, false otherwise
     */
    public boolean removeCourse(String id) {
        return courses.removeIf(c -> c.getId().equalsIgnoreCase(id));
    }

    /**
     * Searches for a course by ID.
     *
     * @param id the course ID
     * @return the course if found, null otherwise
     */
    public Course searchCourse(String id) {
        return courses.stream()
                .filter(c -> c.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Searches for courses by title keyword.
     *
     * @param title the title keyword
     * @return list of matching courses
     */
    public List<Course> searchByTitle(String title) {
        return courses.stream()
                .filter(c -> c.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

    /**
     * Searches for courses by department.
     *
     * @param dept the department name
     * @return list of matching courses
     */
    public List<Course> searchByDepartment(String dept) {
        return courses.stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(dept))
                .toList();
    }

    /**
     * Finds the course with the highest credit value.
     *
     * @return the course with max credit, or null if list is empty
     */
    public Course findMaxCreditCourse() {
        return courses.stream()
                .max(Comparator.comparingInt(Course::getCredit))
                .orElse(null);
    }

    /**
     * Finds the department with the most courses.
     *
     * @return the department name(s) with the most courses, or null if list is empty.
     *         If multiple departments tie, returns them separated by ", ".
     */
    public String findDepartmentWithMostCourses() {
        if (courses.isEmpty()) return null;

        Map<String, Integer> freq = new HashMap<>();
        for (Course c : courses) {
            String dept = c.getDepartment() == null ? "" : c.getDepartment().trim();
            freq.put(dept, freq.getOrDefault(dept, 0) + 1);
        }

        int max = 0;
        for (int v : freq.values()) {
            if (v > max) max = v;
        }

        List<String> best = new ArrayList<>();
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            if (e.getValue() == max) best.add(e.getKey());
        }
        Collections.sort(best);
        return String.join(", ", best);
    }

    /**
     * Sorts the course list by title.
     */
    public void sortByTitle() {
        courses.sort(Comparator.comparing(Course::getTitle));
    }

    /**
     * Displays all courses in formatted output.
     */
    public void displayAll() {
        System.out.printf("%-10s %-20s %-5s %-10s\n", "ID", "Title", "Credit", "Dept");
        courses.forEach(System.out::println);
    }
}
