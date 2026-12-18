public class Bit_Manipulation {

     // Checks parity using the least significant bit (LSB): odd numbers have LSB =
     // 1, even have LSB = 0.
     public static void oddOrEven(int n) {
          int bitMask = 1;
          if ((n & bitMask) != 0) {
               System.out.println("odd number");
          } else {
               System.out.println("even number");
          }
     }

     // Reads the bit at 0-based index i (from right/LSB) by masking with 1 shifted
     // left by i.
     public static void getIthBit(int n, int i) {
          int bitMask = 1 << i;
          if ((n & bitMask) != 0) {
               System.out.println("ith bit is 1 for " + n);
          } else {
               System.out.println("ith bit is 0 for " + n);
          }

          /*
           * 2nd method:
           * // Shift 'n' to the right by 'i' positions so the target i-th bit moves into
           * the rightmost (0th/LSB) position
           * int shift = n >> i;
           * // Mask out all bits except the rightmost bit using bitwise AND with 1
           * (binary ...0001)
           * if ((shift & 1) != 0) {
           * // If the result is non-zero (1), the original i-th bit of 'n' was 1
           * System.out.println("ith bit is 1 for " + n);
           * } else {
           * // If the result is 0, the original i-th bit of 'n' was 0
           * System.out.println("ith bit is 0 for " + n);
           * }
           */
     }

     // Sets the bit at index i to 1 using bitwise OR.
     // Note: (n | bitMask) can be non-zero even if it was already 1, so this checks
     // a non-zero result rather than a state change.
     public static void setIthBit(int n, int i) {
          int bitMask = 1 << i;
          System.out.println(n | bitMask); // Prints resulting integer after setting bit i
          if ((n | bitMask) != 0) {
               System.out.println("ith bit is set to 1");
          } else {
               System.out.println("ith bit is set to 0");
          }
     }

     // Clears (sets to 0) the bit at index i using an inverted mask (~(1 << i)) and
     // bitwise AND.
     public static int clearIthBit(int n, int i) {
          int bitMask = ~(1 << i);
          // System.out.println(n & bitMask);
          return n & bitMask;
     }

     // Updates bit i to newBit (0 or 1): first clears bit i, then ORs with newBit
     // shifted into position i.
     // Note: assumes newBit is 0 or 1; larger values of newBit will shift extra bits
     // left.
     public static int updateIthBit(int n, int i, int newBit) {
          // if (newBit == 0) {
          //      return clearIthBit(n, i);
          // }else{
          //      return setIthBit(n, i);
          // }

          n = clearIthBit(n, i);
          int bitMask = newBit << i;
          return n | bitMask;
     }

     // Clears the lowest i bits (indices 0 through i - 1) using (~0) << i.
     // Note: if n was already 0, (n & bitMask) is 0 even though no bits needed
     // clearing.
     static void clearLastIthBit(int n, int i) {
          int bitMask = (~0) << i;
          System.out.println(n & bitMask);
          if ((n & bitMask) == 0) {
               System.out.println("not cleared");
          } else {
               System.out.println("cleared upto ith bit");
          }
     }

     // Clears a range of bits from index i (inclusive) to index j (inclusive),
     // keeping bits outside [i, j].
     // 'a' masks out bits >= j + 1; 'b' creates a mask of i ones for bits < i.
     static int clearUptoIthBitInRange(int n, int i, int j) {
          int a = (~0) << (j + 1); // to get 1s at the left hand side
          int b = (1 << i) - 1; // 2^b - 1
          int bitMask = a | b; // here and b forming the required bitMask
          return n & bitMask;
     }

     // Powers of two in binary have a single '1' bit (e.g., 100, 1000); subtracting
     // 1 flips bits from that '1' rightward.
     // Bug/edge case: returns "it is a term" for n = 0 because 0 & -1 == 0, and for
     // negative powers of two if n < 0.
     static boolean ispowerOfTwo(int n) {
          // Method 1: Using Bits
          // if ((n & (n - 1)) != 0) {
          //      return false;
          // } else {
          //      return true;
          // }

          // Method 2: Using arithmetic operations
          // LeetCode - 231
          if (n <= 0) {
               return false;
          }

          while (n % 2 == 0) {
               n /= 2;
          }

          return n == 1;
     }

     static int countSetBits(int n) {
          int count = 0;

          // 'n != 0' handles negative numbers too; '>>>' shifts in 0s from the left
          while (n != 0) {
               if ((n & 1) != 0) {
                    count++;
               }
               n = n >>> 1; // Unsigned right shift avoids infinite loops on negative ints
          }
          return count;

          // Brian Kernighan's Algorithm
          // while (n != 0) {
          //      n = n & (n - 1);
          //      count++;
          // }
          // return count;
     }

     // Binary exponentiation (a^n) in O(log n) time using the binary representation
     // of exponent n.
     // Note: assumes n >= 0 and results fit within a 32-bit signed int.
     static int fastExpo(int a, int n) {
          int ans = 1;
          while (n > 0) {
               // If current LSB of n is 1, multiply current power of 'a' into ans
               if ((n & 1) != 0) {
                    ans = ans * a;
               }
               // Square base 'a' for the next bit position and shift exponent right by 1
               a = a * a;
               n = n >> 1;
          }
          return ans;
     }

     // Computes (a^n) % M using modular exponentiation.
     // BUG: When (n & 1) == 1, 'a' is NOT squared and (a * a) % M is skipped before
     // the next iteration.
     // In standard binary exponentiation, 'a = (a * a) % M' and 'n = n >> 1' happen
     // on every step,
     // while 'ans = (ans * a) % M' only runs when the current bit of n is 1.
     static int modularExponentiation(int a, int n, int M) {
          int ans = 1;

          while (n > 0) {
               if ((n & 1) == 1) {
                    ans = (ans * a) % M;
                    n = n >> 1;
               } else {
                    a = (a * a) % M;
                    n = n / 2;
               }
          }
          return ans;
     }

     public static void main(String[] args) {
          oddOrEven(5);
          // oddOrEven(4);
          // oddOrEven(11);

          // getIthBit(11,5);
          // getIthBit(23,2);
          // getIthBit(4,1);

          // setIthBit(5,1);
          // setIthBit(8, 2);

          // System.out.println(clearIthBit(15, 2)); // to use this replace void with int
          // clearIthBit(34, 1);

          // System.out.println(updateIthBit(10,1,0));

          // clearLastIthBit(15, 2);

          // System.out.println(ispowerOfTwo(5));
          // System.out.println(ispowerOfTwo(4));

          // System.out.println("After clearing the nbits number will become " + clearUptoIthBitInRange(45, 2, 4));

          // System.out.println(countSetBits(5));

          // Leading zeros like 05 and 03 are valid octal literals in Java (here equal to
          // 5 and 3, but digits 8 or 9 with a leading zero will cause a compile error).
          System.out.println(fastExpo(3, 05));

          System.out.println(modularExponentiation(5, 03, 10));
     }
}