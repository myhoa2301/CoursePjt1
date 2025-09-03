package iuh.fit.is;

/**
 * Represents a course in the university system.
 *
 * <p>Created on: 02-Sep-2025</p>
 *
 * @author Le Truong My Hoa
 * @version 1.0
 */
public class Course {
    private String id;
    private String title;
    private int credit;
    private String department;

    /**
     * Constructs a new Course with the given details.
     *
     * @param id         the course ID
     * @param title      the course title
     * @param credit     the number of credits
     * @param department the department offering the course
     */
    public Course(String id, String title, int credit, String department) {
        setId(id);
        setTitle(title);
        setCredit(credit);
        setDepartment(department);
    }

    /**
     * Gets the course ID.
     *
     * @return the course ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the course ID.
     *
     * @param id the course ID to set
     */
    public void setId(String id) {
        if (id == null || id.length() < 3 || !id.matches("[a-zA-Z0-9]+"))
            throw new IllegalArgumentException("ID must have at least 3 characters and contain only letters or digits");
        this.id = id;
    }

    /**
     * Gets the course title.
     *
     * @return the course title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the course title.
     *
     * @param title the course title to set
     */
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Title must not be empty");
        this.title = title;
    }

    /**
     * Gets the number of credits.
     *
     * @return the number of credits
     */
    public int getCredit() {
        return credit;
    }

    /**
     * Sets the number of credits.
     *
     * @param credit the number of credits to set
     */
    public void setCredit(int credit) {
        if (credit <= 0)
            throw new IllegalArgumentException("Credit must be greater than 0");
        this.credit = credit;
    }

    /**
     * Gets the department name.
     *
     * @return the department name
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the department name.
     *
     * @param department the department name to set
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Returns a formatted string representation of the course.
     *
     * @return formatted course details
     */
    @Override
    public String toString() {
        return String.format("%-10s %-20s %-5d %-10s", id, title, credit, department);
    }
}