
import java.util.ArrayList;
import java.util.Scanner;

public class StudyPlanner {
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> assignments = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Study Planner ---");
            System.out.println("1. Add assignment");
            System.out.println("2. View assignments");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Enter assignment name: ");
                String name = input.nextLine();

                System.out.print("Enter due date: ");
                String dueDate = input.nextLine();

                System.out.print("Enter status: ");
                String status = input.nextLine();

                String assignment = name + " | Due: " + dueDate + " | Status: " + status;
                assignments.add(assignment);

                System.out.println("Assignment added!");
            } else if (choice == 2) {
                System.out.println("\nYour assignments:");
                for (int i = 0; i < assignments.size(); i++) {
                    System.out.println((i + 1) + ". " + assignments.get(i));
                }
            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}