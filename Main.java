import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String studentName = "";
        String studentID = "";
        int numCourses = 0;
        int[] marks = new int[5];

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Enter Student Details");
            System.out.println("2. Enter Marks");
            System.out.println("3. Display Marks Info");
            System.out.println("4. Display Student Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    studentName = sc.nextLine().trim();
                    studentName = studentName.substring(0,1).toUpperCase() + studentName.substring(1);

                    System.out.print("Enter ID Number (starts with 4): ");
                    studentID = sc.nextLine().trim();

                    System.out.print("How many courses last semester (max 5): ");
                    numCourses = sc.nextInt();
                    if (numCourses > 5) numCourses = 5;
                    break;

                case 2:
                    for (int i = 0; i < numCourses; i++) {
                        System.out.print("Enter mark for course " + (i + 1) + ": ");
                        marks[i] = sc.nextInt();
                    }
                    break;

                case 3:
                    if (numCourses == 0) {
                        System.out.println("No data entered.");
                        break;
                    }
                    int sum = 0, max = marks[0], min = marks[0];
                    for (int i = 0; i < numCourses; i++) {
                        sum += marks[i];
                        if (marks[i] > max) max = marks[i];
                        if (marks[i] < min) min = marks[i];
                        System.out.println("Course " + (i+1) + ": " + marks[i] + " " + (marks[i]>=60?"Pass":"Fail"));
                    }
                    double avg = (double) sum / numCourses;
                    System.out.println("Average = " + avg);
                    System.out.println("Max = " + max + "  Min = " + min);
                    break;

                case 4:
                    System.out.println("Name: " + studentName);
                    System.out.println("KKU ID: " + studentID);
                    System.out.println("Courses: " + numCourses);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}