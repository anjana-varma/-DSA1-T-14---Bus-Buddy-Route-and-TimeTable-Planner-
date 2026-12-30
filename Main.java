
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("          WELCOME TO BUSBUDDY");
            System.out.println("       Route and Timetable Planner");
            System.out.println("====================================");

            System.out.println("1. View Bus Routes");
            System.out.println("2. View Bus Timetable");
            System.out.println("3. Find Route (Module 2 - Recursion)");
            System.out.println("4. Analyze Complexity (Module 1)");
            System.out.println("5. Find Travel Time Pair (Module 3)");
            System.out.println("6. Find Continuous Journey (Module 3)");
            System.out.println("7. Calculate Journey Time (Module 3)");
            System.out.println("8. Search Bus Timetable (Module 4)");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Bus Stops:");
                    System.out.println("1. Miyapur");
                    System.out.println("2. JNTU");
                    System.out.println("3. Kukatpally");
                    System.out.println("4. Ameerpet");
                    System.out.println("5. Secunderabad");
                    break;

                case 2:
                    System.out.println("\n========== BUS TIMETABLE ==========");
                    System.out.println("7:00 AM");
                    System.out.println("8:00 AM");
                    System.out.println("9:00 AM");
                    System.out.println("10:00 AM");
                    System.out.println("11:00 AM");
                    System.out.println("12:00 PM");
                    System.out.println("1:00 PM");
                    break;

                case 3:
                    BusBuddy1.findRoute();
                    break;

                case 4:
                    BusBuddy1.analyzeSorting();
                    break;

                case 5:
                    BusBuddy2.twoPointer();
                    break;

                case 6:
                    BusBuddy2.slidingWindow();
                    break;

                case 7:
                    BusBuddy2.prefixSum();
                    break;

                case 8:
                    BusBuddy2.searchBus();
                    break;

                case 9:
                    System.out.println("Thank you for using BusBuddy!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}
