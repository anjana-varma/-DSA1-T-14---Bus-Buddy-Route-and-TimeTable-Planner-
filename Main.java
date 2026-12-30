
import java.util.*;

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
            System.out.println("3. Find Route (Module 2)");
            System.out.println("4. Analyze Route Sorting (Module 1)");
            System.out.println("5. Find Travel Time Pair (Module 3)");
            System.out.println("6. Find Continuous Journey (Module 3)");
            System.out.println("7. Calculate Journey Time (Module 3)");
            System.out.println("8. Search Bus Timetable (Module 4)");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRoutes();
                    break;

                case 2:
                    viewTimetable();
                    break;

                case 3:
                    Module2.findRoute();
                    break;

                case 4:
                    Module1.analyzeSorting();
                    break;

                case 5:
                    Module3.twoPointer();
                    break;

                case 6:
                    Module3.slidingWindow();
                    break;

                case 7:
                    Module3.prefixSum();
                    break;

                case 8:
                    Module4.searchBus();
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


    // ==========================================
    // VIEW BUS ROUTES
    // ==========================================

    static void viewRoutes() {

        System.out.println("\n========== BUS ROUTES ==========");
        System.out.println("Route 101: Miyapur -> JNTU -> Kukatpally");
        System.out.println("Route 102: Bachupally -> Nizampet -> Miyapur");
        System.out.println("Route 103: Kukatpally -> Ameerpet -> Secunderabad");
        System.out.println("Route 104: Miyapur -> Hafeezpet -> Hitech City");
    }


    // ==========================================
    // VIEW BUS TIMETABLE
    // ==========================================

    static void viewTimetable() {

        System.out.println("\n========== BUS TIMETABLE ==========");
        System.out.println("Bus 101 : 07:00 AM");
        System.out.println("Bus 102 : 08:00 AM");
        System.out.println("Bus 103 : 09:00 AM");
        System.out.println("Bus 104 : 10:00 AM");
        System.out.println("Bus 105 : 11:00 AM");
    }


    // ==========================================
    // MODULE 1: COMPLEXITY AND SORTING
    // ==========================================

    static class Module1 {

        static void analyzeSorting() {

            int[] distances = {45, 20, 60, 15, 35, 10};

            int[] bruteForce = distances.clone();
            int[] optimized = distances.clone();

            int comparisons = 0;

            // Bubble Sort
            for (int i = 0; i < bruteForce.length - 1; i++) {

                for (int j = 0; j < bruteForce.length - i - 1; j++) {

                    comparisons++;

                    if (bruteForce[j] > bruteForce[j + 1]) {

                        int temp = bruteForce[j];
                        bruteForce[j] = bruteForce[j + 1];
                        bruteForce[j + 1] = temp;
                    }
                }
            }

            // Optimized Sorting
            Arrays.sort(optimized);

            System.out.println("\n========== MODULE 1 ==========");

            System.out.println("Original route distances: "
                    + Arrays.toString(distances));

            System.out.println("Bubble Sort Result: "
                    + Arrays.toString(bruteForce));

            System.out.println("Bubble Sort Comparisons: " + comparisons);

            System.out.println("Optimized Sort Result: "
                    + Arrays.toString(optimized));

            System.out.println("\nBubble Sort: O(n^2)");
            System.out.println("Arrays.sort(): O(n log n) for primitive arrays");
            System.out.println("Both use O(n) extra space here for their copies.");
        }
    }


    // ==========================================
    // MODULE 2: RECURSION AND DFS
    // ==========================================

    static class Module2 {

        static String[] stops = {
            "Miyapur",
            "JNTU",
            "Kukatpally",
            "Ameerpet",
            "Secunderabad"
        };

        static int[][] connections = {
            {0, 1},
            {1, 2},
            {2, 3},
            {3, 4},
            {1, 3}
        };

        static boolean[] visited;
        static List<Integer> path;


        static boolean recursiveSearch(int current, int destination) {

            visited[current] = true;
            path.add(current);

            // Base Case
            if (current == destination) {
                return true;
            }

            // Recursive Case
            for (int[] connection : connections) {

                int next = -1;

                if (connection[0] == current) {
                    next = connection[1];
                }
                else if (connection[1] == current) {
                    next = connection[0];
                }

                if (next != -1 && !visited[next]) {

                    if (recursiveSearch(next, destination)) {
                        return true;
                    }
                }
            }

            // Backtracking
            path.remove(path.size() - 1);

            return false;
        }


        static void findRoute() {

            System.out.println("\n========== MODULE 2 ==========");
            System.out.println("RECURSIVE BUS ROUTE FINDER");

            System.out.println("\nAvailable Stops:");

            for (int i = 0; i < stops.length; i++) {
                System.out.println(i + ". " + stops[i]);
            }

            System.out.print("\nEnter starting stop number: ");
            int start = sc.nextInt();

            System.out.print("Enter destination stop number: ");
            int end = sc.nextInt();

            if (start < 0 || start >= stops.length ||
                end < 0 || end >= stops.length) {

                System.out.println("Invalid stop number.");
                return;
            }

            visited = new boolean[stops.length];
            path = new ArrayList<>();

            if (recursiveSearch(start, end)) {

                System.out.println("\nRoute Found:");

                for (int i = 0; i < path.size(); i++) {

                    System.out.print(stops[path.get(i)]);

                    if (i < path.size() - 1) {
                        System.out.print(" -> ");
                    }
                }

                System.out.println();

            } else {
                System.out.println("No route available.");
            }
        }
    }


    // ==========================================
    // MODULE 3: ARRAYS AND CORE PATTERNS
    // ==========================================

    static class Module3 {

        // Two Pointer
        static void twoPointer() {

            int[] travelTimes = {10, 15, 20, 25, 30};

            int target = 40;

            int left = 0;
            int right = travelTimes.length - 1;

            System.out.println("\n========== TWO POINTER ==========");

            while (left < right) {

                int sum = travelTimes[left] + travelTimes[right];

                if (sum == target) {

                    System.out.println("Travel times found: "
                            + travelTimes[left] + " + "
                            + travelTimes[right]);

                    System.out.println("Target: " + target);
                    return;

                } else if (sum < target) {

                    left++;

                } else {

                    right--;
                }
            }

            System.out.println("No matching pair found.");
        }


        // Sliding Window
        static void slidingWindow() {

            int[] travelTimes = {10, 15, 20, 25, 30};

            int budget = 50;
            int sum = 0;
            int left = 0;
            int maxStops = 0;

            System.out.println("\n========== SLIDING WINDOW ==========");

            for (int right = 0; right < travelTimes.length; right++) {

                sum += travelTimes[right];

                while (sum > budget) {

                    sum -= travelTimes[left];
                    left++;
                }

                maxStops = Math.max(maxStops, right - left + 1);
            }

            System.out.println("Maximum continuous journey segments: "
                    + maxStops);

            System.out.println("Time Budget: " + budget + " minutes");
        }


        // Prefix Sum
        static void prefixSum() {

            int[] travelTimes = {10, 15, 20, 25, 30};

            int[] prefix = new int[travelTimes.length + 1];

            for (int i = 0; i < travelTimes.length; i++) {

                prefix[i + 1] = prefix[i] + travelTimes[i];
            }

            System.out.println("\n========== PREFIX SUM ==========");

            System.out.println("Total journey time: "
                    + prefix[travelTimes.length] + " minutes");

            System.out.print("Enter starting segment index (0-4): ");
            int left = sc.nextInt();

            System.out.print("Enter ending segment index (0-4): ");
            int right = sc.nextInt();

            if (left < 0 || left >= travelTimes.length ||
                right < left || right >= travelTimes.length) {

                System.out.println("Invalid range.");
                return;
            }

            int rangeSum = prefix[right + 1] - prefix[left];

            System.out.println("Journey time between segments: "
                    + rangeSum + " minutes");

            System.out.println("Range Query Complexity: O(1)");
        }
    }


    // ==========================================
    // MODULE 4: SEARCHING AND BINARY SEARCH
    // ==========================================

    static class Module4 {

        static int[] departureTimes = {
            420, 480, 540, 600, 660, 720, 780
        };


        // Linear Search
        static int linearSearch(int target) {

            for (int i = 0; i < departureTimes.length; i++) {

                if (departureTimes[i] == target) {
                    return i;
                }
            }

            return -1;
        }


        // Binary Search
        static int binarySearch(int target) {

            int left = 0;
            int right = departureTimes.length - 1;

            while (left <= right) {

                int mid = left + (right - left) / 2;

                if (departureTimes[mid] == target) {
                    return mid;

                } else if (departureTimes[mid] < target) {
                    left = mid + 1;

                } else {
                    right = mid - 1;
                }
            }

            return -1;
        }


        // Find Next Available Bus
        static int nextDeparture(int target) {

            int left = 0;
            int right = departureTimes.length;

            while (left < right) {

                int mid = left + (right - left) / 2;

                if (departureTimes[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            return left;
        }


        // Search Bus
        static void searchBus() {

            System.out.println("\n========== MODULE 4 ==========");
            System.out.println("BUS TIMETABLE SEARCH");

            System.out.println("\nAvailable departure times:");

            for (int time : departureTimes) {

                int hour = time / 60;
                int minute = time % 60;

                System.out.printf("%02d:%02d%n", hour, minute);
            }

            System.out.print("\nEnter departure hour (24-hour format): ");
            int hour = sc.nextInt();

            System.out.print("Enter minutes: ");
            int minute = sc.nextInt();

            if (hour < 0 || hour > 23 ||
                minute < 0 || minute > 59) {

                System.out.println("Invalid time.");
                return;
            }

            int target = hour * 60 + minute;

            int linearResult = linearSearch(target);
            int binaryResult = binarySearch(target);

            System.out.println("\nLinear Search Result: "
                    + (linearResult == -1
                    ? "Not Found"
                    : "Found at index " + linearResult));

            System.out.println("Binary Search Result: "
                    + (binaryResult == -1
                    ? "Not Found"
                    : "Found at index " + binaryResult));

            int next = nextDeparture(target);

            if (next < departureTimes.length) {

                int time = departureTimes[next];

                System.out.printf("\nNext Available Bus: %02d:%02d%n",
                        time / 60, time % 60);

            } else {
                System.out.println("\nNo more buses available today.");
            }

            System.out.println("\nLinear Search: O(n)");
            System.out.println("Binary Search: O(log n)");
        }
    }
}
