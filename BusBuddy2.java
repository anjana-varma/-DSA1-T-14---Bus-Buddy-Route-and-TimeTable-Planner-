
public class BusBuddy2 {

    // MODULE 3: ARRAYS AND CORE PATTERNS

    static int[] travelTimes = {10, 15, 20, 25, 30};

    // TWO POINTER
    public static void twoPointer() {

        int target = 40;

        int left = 0;
        int right = travelTimes.length - 1;

        System.out.println("\n========== TWO POINTER ==========");

        while (left < right) {

            int sum = travelTimes[left] + travelTimes[right];

            if (sum == target) {

                System.out.println("Pair Found: " +
                    travelTimes[left] + " + " +
                    travelTimes[right]);

                System.out.println("Target: " + target);
                return;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }

        System.out.println("No pair found.");
    }


    // SLIDING WINDOW
    public static void slidingWindow() {

        int budget = 50;

        int left = 0;
        int sum = 0;
        int maxSegments = 0;

        System.out.println("\n========== SLIDING WINDOW ==========");

        for (int right = 0; right < travelTimes.length; right++) {

            sum += travelTimes[right];

            while (sum > budget) {

                sum -= travelTimes[left];
                left++;
            }

            maxSegments = Math.max(
                maxSegments,
                right - left + 1
            );
        }

        System.out.println("Time Budget: " + budget + " minutes");

        System.out.println(
            "Maximum consecutive journey segments: " + maxSegments
        );
    }


    // PREFIX SUM
    public static void prefixSum() {

        int[] prefix = new int[travelTimes.length + 1];

        for (int i = 0; i < travelTimes.length; i++) {

            prefix[i + 1] = prefix[i] + travelTimes[i];
        }

        System.out.println("\n========== PREFIX SUM ==========");

        System.out.println(
            "Total Journey Time: " +
            prefix[travelTimes.length] + " minutes"
        );

        System.out.print("Enter starting segment index (0-4): ");
        int left = Main.sc.nextInt();

        System.out.print("Enter ending segment index (0-4): ");
        int right = Main.sc.nextInt();

        if (left < 0 || right >= travelTimes.length || left > right) {

            System.out.println("Invalid segment range.");
            return;
        }

        int rangeSum = prefix[right + 1] - prefix[left];

        System.out.println(
            "Journey time between segments: " +
            rangeSum + " minutes"
        );

        System.out.println("Range Query Complexity: O(1)");
    }


    // MODULE 4: SEARCHING

    static int[] departureTimes = {
        420, 480, 540, 600, 660, 720, 780
    };

    // LINEAR SEARCH
    static int linearSearch(int target) {

        for (int i = 0; i < departureTimes.length; i++) {

            if (departureTimes[i] == target) {
                return i;
            }
        }

        return -1;
    }


    // BINARY SEARCH
    static int binarySearch(int target) {

        int left = 0;
        int right = departureTimes.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (departureTimes[mid] == target) {
                return mid;
            }
            else if (departureTimes[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return -1;
    }


    // FIND NEXT DEPARTURE
    static int nextDeparture(int target) {

        int left = 0;
        int right = departureTimes.length;

        while (left < right) {

            int mid = (left + right) / 2;

            if (departureTimes[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid;
            }
        }

        return left;
    }


    // FORMAT TIME
    static String formatTime(int time) {

        int hour = time / 60;
        int minute = time % 60;

        String period = hour >= 12 ? "PM" : "AM";

        hour = hour % 12;

        if (hour == 0) {
            hour = 12;
        }

        return String.format("%02d:%02d %s", hour, minute, period);
    }


    // SEARCH BUS
    public static void searchBus() {

        System.out.println("\n========== MODULE 4 ==========");
        System.out.println("BUS TIMETABLE SEARCH");

        System.out.print("Enter hour (1-12): ");
        int hour = Main.sc.nextInt();

        System.out.print("Enter minute (0-59): ");
        int minute = Main.sc.nextInt();

        System.out.print("Enter AM or PM (1 for AM, 2 for PM): ");
        int period = Main.sc.nextInt();

        if (hour < 1 || hour > 12 ||
            minute < 0 || minute > 59 ||
            (period != 1 && period != 2)) {

            System.out.println("Invalid time.");
            return;
        }

        int convertedHour = hour % 12;

        if (period == 2) {
            convertedHour += 12;
        }

        int target = convertedHour * 60 + minute;

        int linearResult = linearSearch(target);
        int binaryResult = binarySearch(target);

        System.out.println("\nLinear Search Result: " +
            (linearResult == -1 ? "Not Found" :
            formatTime(departureTimes[linearResult])));

        System.out.println("Binary Search Result: " +
            (binaryResult == -1 ? "Not Found" :
            formatTime(departureTimes[binaryResult])));

        int next = nextDeparture(target);

        if (next < departureTimes.length) {
            System.out.println("Next Available Bus: " +
                formatTime(departureTimes[next]));
        }
        else {
            System.out.println("No more buses available.");
        }

        System.out.println("\nLinear Search: O(n)");
        System.out.println("Binary Search: O(log n)");
    }
}
