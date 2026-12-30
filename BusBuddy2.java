// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
public class BusBuddy2 {
   static int[] travelTimes = new int[]{10, 15, 20, 25, 30};
   static int[] departureTimes = new int[]{420, 480, 540, 600, 660, 720, 780};

   public BusBuddy2() {
   }

   public static void twoPointer() {
      byte var0 = 40;
      int var1 = 0;
      int var2 = travelTimes.length - 1;
      System.out.println("\n========== TWO POINTER ==========");

      while(var1 < var2) {
         int var3 = travelTimes[var1] + travelTimes[var2];
         if (var3 == var0) {
            int var10001 = travelTimes[var1];
            System.out.println("Pair Found: " + var10001 + " + " + travelTimes[var2]);
            System.out.println("Target: " + var0);
            return;
         }

         if (var3 < var0) {
            ++var1;
         } else {
            --var2;
         }
      }

      System.out.println("No pair found.");
   }

   public static void slidingWindow() {
      byte var0 = 50;
      int var1 = 0;
      int var2 = 0;
      int var3 = 0;
      System.out.println("\n========== SLIDING WINDOW ==========");

      for(int var4 = 0; var4 < travelTimes.length; ++var4) {
         for(var2 += travelTimes[var4]; var2 > var0; ++var1) {
            var2 -= travelTimes[var1];
         }

         var3 = Math.max(var3, var4 - var1 + 1);
      }

      System.out.println("Time Budget: " + var0 + " minutes");
      System.out.println("Maximum consecutive journey segments: " + var3);
   }

   public static void prefixSum() {
      int[] var0 = new int[travelTimes.length + 1];

      for(int var1 = 0; var1 < travelTimes.length; ++var1) {
         var0[var1 + 1] = var0[var1] + travelTimes[var1];
      }

      System.out.println("\n========== PREFIX SUM ==========");
      System.out.println("Total Journey Time: " + var0[travelTimes.length] + " minutes");
      System.out.print("Enter starting segment index (0-4): ");
      int var4 = Main.sc.nextInt();
      System.out.print("Enter ending segment index (0-4): ");
      int var2 = Main.sc.nextInt();
      if (var4 >= 0 && var2 < travelTimes.length && var4 <= var2) {
         int var3 = var0[var2 + 1] - var0[var4];
         System.out.println("Journey time between segments: " + var3 + " minutes");
         System.out.println("Range Query Complexity: O(1)");
      } else {
         System.out.println("Invalid segment range.");
      }
   }

   static int linearSearch(int var0) {
      for(int var1 = 0; var1 < departureTimes.length; ++var1) {
         if (departureTimes[var1] == var0) {
            return var1;
         }
      }

      return -1;
   }

   static int binarySearch(int var0) {
      int var1 = 0;
      int var2 = departureTimes.length - 1;

      while(var1 <= var2) {
         int var3 = (var1 + var2) / 2;
         if (departureTimes[var3] == var0) {
            return var3;
         }

         if (departureTimes[var3] < var0) {
            var1 = var3 + 1;
         } else {
            var2 = var3 - 1;
         }
      }

      return -1;
   }

   static int nextDeparture(int var0) {
      int var1 = 0;
      int var2 = departureTimes.length;

      while(var1 < var2) {
         int var3 = (var1 + var2) / 2;
         if (departureTimes[var3] < var0) {
            var1 = var3 + 1;
         } else {
            var2 = var3;
         }
      }

      return var1;
   }

   static String formatTime(int var0) {
      int var1 = var0 / 60;
      int var2 = var0 % 60;
      String var3 = var1 >= 12 ? "PM" : "AM";
      var1 %= 12;
      if (var1 == 0) {
         var1 = 12;
      }

      return String.format("%02d:%02d %s", var1, var2, var3);
   }

   public static void searchBus() {
      System.out.println("\n========== MODULE 4 ==========");
      System.out.println("BUS TIMETABLE SEARCH");
      System.out.print("Enter hour (1-12): ");
      int var0 = Main.sc.nextInt();
      System.out.print("Enter minute (0-59): ");
      int var1 = Main.sc.nextInt();
      System.out.print("Enter AM or PM (1 for AM, 2 for PM): ");
      int var2 = Main.sc.nextInt();
      if (var0 >= 1 && var0 <= 12 && var1 >= 0 && var1 <= 59 && (var2 == 1 || var2 == 2)) {
         int var3 = var0 % 12;
         if (var2 == 2) {
            var3 += 12;
         }

         int var4 = var3 * 60 + var1;
         int var5 = linearSearch(var4);
         int var6 = binarySearch(var4);
         String var10001 = var5 == -1 ? "Not Found" : formatTime(departureTimes[var5]);
         System.out.println("\nLinear Search Result: " + var10001);
         var10001 = var6 == -1 ? "Not Found" : formatTime(departureTimes[var6]);
         System.out.println("Binary Search Result: " + var10001);
         int var7 = nextDeparture(var4);
         if (var7 < departureTimes.length) {
            int var9 = departureTimes[var7];
            System.out.println("Next Available Bus: " + formatTime(var9));
         } else {
            System.out.println("No more buses available.");
         }

         System.out.println("\nLinear Search: O(n)");
         System.out.println("Binary Search: O(log n)");
      } else {
         System.out.println("Invalid time.");
      }
   }
}
