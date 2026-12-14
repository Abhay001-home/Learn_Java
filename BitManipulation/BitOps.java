/**
 * BitOps
 */
public class BitOps {
     public static void main(String[] args) {
          int n = 6; // Binary: 0110

          // Check even or odd: lowest bit is 0 for even, 1 for odd
          boolean isEven = (n & 1) == 0; // true

          // Multiply and divide by 2 using shifts
          int doubled = n << 1; // 12 (1100)  LEFT-SHIFT operator
          int halved = n >> 1; // 3 (0011)  RIGHT-SHIFT operator

          // Toggle bit at position 0 (flip the last bit)
          int toggled = n ^ 1; // 7 (0111)  XOR operator

          // Print binary representation easily while learning
          System.out.println("Binary of 6: " + Integer.toBinaryString(n)); // "110"  direct implementation with the help of a method
          System.out.println("isEven: " + isEven + ", doubled: " + doubled + ", halved: " + halved + ", toggled: " + toggled);

          int a = 5;
          int flipped = ~a; // Flips all 32 bits of 5  <- (4 bytes * 8 bits)

          System.out.println("a = " + a);
          System.out.println("~a = " + flipped); // -6

          // Show the last 8 bits to see the flipped 0s and 1s clearly
          String aBits8 = String.format("%8s", Integer.toBinaryString(a & 0xFF)).replace(' ', '0');
          String flippedBits8 = String.format("%8s", Integer.toBinaryString(flipped & 0xFF)).replace(' ', '0');

          System.out.println("Last 8 bits of a : " + aBits8); // 00000101
          System.out.println("Last 8 bits of ~a: " + flippedBits8); // 11111010

          // Applying ~ a second time restores the original value
          System.out.println("~~a = " + (~flipped)); // 5
     }
}