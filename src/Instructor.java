public class Instructor {
    String firstName;
    String lastName;
    int numCourses;
    
    public Instructor(String firstName, String lastName, int numCourses) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.numCourses = numCourses;
    }
    
    @Override
    public String toString() {
        return firstName + " " + lastName + " | Courses: " + numCourses;
    }
}
