
import java.util.*;

public class BusBuddy1 {

    // ==========================================
    // MODULE 1: SORTING
    // ==========================================

    public static void analyzeSorting() {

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


    // ==========================================
    // MODULE 2: RECURSIVE DFS
    // ==========================================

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
            } else if (connection[1] == current) {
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


    // MODULE 2 MENU METHOD
    public static void findRoute() {

        System.out.println("\n========== MODULE 2 ==========");
        System.out.println("RECURSIVE BUS ROUTE FINDER");

        System.out.println("\nAvailable Stops:");

        for (int i = 0; i < stops.length; i++) {
            System.out.println(i + ". " + stops[i]);
        }

        System.out.print("\nEnter starting stop number: ");
        int start = Main.sc.nextInt();

        System.out.print("Enter destination stop number: ");
        int end = Main.sc.nextInt();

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
