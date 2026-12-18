public class IntroRecursion {

     // Prints numbers in decreasing order from n down to 1
     static void printDec(int n) {
          // Base case: stop once n drops below 1
          if (n < 1) {
               return;
          }
          System.out.print(n + " ");
          // Recursive step: move toward the base case with n - 1
          printDec(n - 1);
     }

     // Prints numbers in increasing order from 1 up to n
     static void printInc(int n) {
          // Base case: stop once n drops below 1
          if (n < 1) {
               return;
          }

          // Recurse first so smaller numbers finish and print first
          printInc(n - 1);
          System.out.print(n + " ");
     }

     // Returns the factorial of n (n!)
     static int facTorial(int n) {
          // Base case: 0! = 1 and 1! = 1
          if (n <= 1)
               return 1;

          // Recursive step: n! = n * (n - 1)!
          return n * facTorial(n - 1);
     }

     // Returns the sum of integers from 1 to n (0 if n is 0)
     static int sumUptoN(int n) {
          // Base case: sum up to 0 is 0, sum up to 1 is 1
          if (n == 0 || n == 1)
               return n;

          // Recursive step: add current n to the sum of first (n - 1) terms
          return n + sumUptoN(n - 1);
     }

     // Returns the nth Fibonacci number (0-indexed: 0, 1, 1, 2, 3, 5, ...)
     static int fibOnacci(int n) {
          // Base case: F(0) = 0 and F(1) = 1
          if (n == 0 || n == 1)
               return n;

          // Recursive step: sum of the previous two Fibonacci numbers
          return fibOnacci(n - 1) + fibOnacci(n - 2);
     }

     // Checks whether the array is sorted in non-decreasing order from index 'start'
     static boolean isSorted(int[] arr, int start) {
          // Base case: reached the last element with no violations found
          if (start == arr.length - 1)
               return true;

          // If current element is greater than the next, array is not sorted
          if (arr[start] > arr[start + 1])
               return false;

          // Recursive step: check the remaining subarray starting at start + 1
          return isSorted(arr, start + 1);
     }

     public static int firstOcc(int arr[], int key, int i) {
          // Note: if the key is at the very last index (arr.length - 1),
          // checking arr[i] == key before i == arr.length - 1 avoids missing it.
          if (i == arr.length - 1) {
               return -1;
          }

          // Found the key at current index i
          if (arr[i] == key) {
               return i;
          }

          // Recursive step: search the rest of the array starting at i + 1
          return firstOcc(arr, key, i + 1);
     }

     public static int lastOcc(int arr[], int key, int i) {
          // Base case: moved past the end of the array, so key not found here
          if (i == arr.length) {
               return -1;
          }

          // Recurse to the end first so we inspect occurrences from right to left
          int isFound = lastOcc(arr, key, i + 1);

          // If no later index matched and current element equals key, this is the last
          // occurrence
          if (isFound == -1 && arr[i] == key) {
               return i;
          }

          // Propagate the found index (or -1) back up the call stack
          return isFound;
     }

     public static int powerXn(int base, int exponent) {
          // Base cases: base^0 = 1 and base^1 = base
          if (exponent == 0) {
               return 1;
          } 
          // Recursive step: base^exponent = base * base^(exponent - 1)
          return base * powerXn(base, exponent - 1);
     }

     public static int powerXnOptimized(int base, int exponent) {
          // Base case: any number (in this context) to the power 0 is 1
          if (exponent == 0) {
               return 1;
          }

          // Compute base^(exponent / 2) once instead of recomputing it twice
          int halfPower = powerXnOptimized(base, exponent / 2);

          // Square the half-power to get base^(2 * (exponent / 2))
          int halfPowerSq = halfPower * halfPower;

          // If exponent is odd, multiply by one extra factor of base
          if (exponent % 2 != 0) {
               halfPowerSq = base * halfPowerSq;
          }

          return halfPowerSq;
     }

     public static void main(String[] args) {
          printDec(5);

          printInc(10);

          System.out.println(facTorial(5));

          System.out.println(sumUptoN(10));

          System.out.println(fibOnacci(10));

          int[] array = { 1, 2, 4, 5, 3 };
          System.out.println(isSorted(array, 0));

          // System.out.println(myPow);
          int[] arr = { 1, 2, 1, 3, 4, 4 };
          System.out.println(firstOcc(arr, 4, 0));

          System.out.println(lastOcc(arr, 4, 0));

          System.out.println(powerXn(10, 2));

          System.out.println(powerXnOptimized(2, 12));
     }
}