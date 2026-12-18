public class RecursionProblem {

     // Counts ways to tile a 2 x n floor using 2 x 1 tiles (vertical or horizontal)
     public static int tiling(int n) {
          // Base case: 1 way for width 0 (no tiles needed) and 1 way for width 1 (one
          // vertical tile)
          if (n == 0 || n == 1) {
               return 1;
          }

          // Place 1 vertical tile -> remaining floor size is 2 x (n - 1)
          int vertical = tiling(n - 1);

          // Place 2 horizontal tiles stacked -> remaining floor size is 2 x (n - 2)
          int horizontal = tiling(n - 2);

          // Total ways is the sum of both choices
          return vertical + horizontal;
     }

     // Prints 'str' with duplicate lowercase letters ('a'-'z') removed in first-seen order
     public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean map[]) {
          // Base case: processed all characters in str
          if (idx == str.length()) {
               System.out.println(newStr);
               return;
          }

          char currChar = str.charAt(idx);

          // If already seen, skip appending and move to the next index
          if (map[currChar - 'a'] == true) {
               removeDuplicates(str, idx + 1, newStr, map);
          } else {
               // Mark character as visited, append it, and continue
               map[currChar - 'a'] = true;
               removeDuplicates(str, idx + 1, newStr.append(currChar), map);
          }
     }

     // Counts ways 'n' friends can remain single or pair up (each friend used at
     // most once)
     public static int friendsPairing(int n) {
          // Base case: 1 friend -> 1 way (single); 2 friends -> 2 ways (both single or 1
          // pair)
          if (n == 1 || n == 2) {
               return n;
          }

          // Choice 1: current friend stays single -> solve for remaining (n - 1) friends
          int currFrnd = friendsPairing(n - 1);

          // Choice 2: current friend pairs with any of the other (n - 1) friends -> solve
          // for remaining (n - 2)
          int othFrnd = friendsPairing(n - 2);

          // Total ways = ways staying single + (choices for partner) * (ways for
          // remaining n - 2)
          return currFrnd + (n - 1) * othFrnd;
     }

     // Prints all binary strings of length 'n' with no consecutive '1's
     public static void binaryString(int n, int lastPlace, String str) {
          // Base case: built a string of the target length
          if (n == 0) {
               System.out.println(str);
               return;
          }

          // Always allowed to append '0'; next lastPlace becomes 0
          binaryString(n - 1, 0, str + "0");

          // Only allowed to append '1' if the previous character was '0'
          if (lastPlace == 0) {
               binaryString(n - 1, 1, str + "1");
          }
     }

     public static void main(String[] args) {
          // Expected output: 34 (8th Fibonacci-like term)
          System.out.println(tiling(8));

          // Note: passing new StringBuilder(" ") starts with a leading space; use new
          // StringBuilder("") for clean output
          String str = "abhaykumarverma"; 
          removeDuplicates(str, 0, new StringBuilder(" "), new boolean[26]);

          // Expected output: 10 ways for 4 friends
          System.out.println(friendsPairing(4));

          // Expected output: 000, 001, 010, 100, 101 (5 strings of length 3 without
          // adjacent 1s)
          binaryString(3, 0, "");
     }
}