import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CourseDAO dao = new CourseDAO();

        while (true) {

            System.out.println("\n===== COURSE REGISTRATION SYSTEM =====");

            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Update Course Duration");
            System.out.println("4. Delete Course");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Course ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Course Name: ");
                    String name = sc.nextLine();

                    System.out.print("Instructor: ");
                    String instructor = sc.nextLine();

                    System.out.print("Duration: ");
                    int duration = sc.nextInt();

                    Course c = new Course(
                            id,
                            name,
                            instructor,
                            duration);

                    dao.addCourse(c);

                    break;

                case 2:

                    dao.viewCourses();

                    break;

                case 3:

                    System.out.print("Course ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("New Duration: ");
                    int newDuration = sc.nextInt();

                    dao.updateDuration(
                            updateId,
                            newDuration);

                    break;

                case 4:

                    System.out.print("Course ID: ");

                    int deleteId = sc.nextInt();

                    dao.deleteCourse(deleteId);

                    break;

                case 5:

                    System.out.println("Thank You");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}