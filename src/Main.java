import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InstructorQueue instructorQueue = new InstructorQueue(5);

        //Get some instructors
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < 5; i++){
            System.out.print("Enter Instructor First Name: ");
            String firstName = scanner.next();
            System.out.print("Enter Instructor Last Name: ");
            String lastName = scanner.next();
            System.out.print("Enter Instructor Course amount: ");
            int numCourses = scanner.nextInt();

            instructorQueue.enqueue(new Instructor(firstName, lastName, numCourses));
        }
        scanner.close();

        //display original
        System.out.println("Original Queue: ");
        instructorQueue.display();

        //sort by last name
        System.out.println("Sorted by Last Name: ");
        instructorQueue.sortByLastName(0, 4);
        instructorQueue.display();

        //sort by courses
        System.out.println("Sorted by Courses: ");
        instructorQueue.sortByCourses(0, 4);
        instructorQueue.display();

    }

}
