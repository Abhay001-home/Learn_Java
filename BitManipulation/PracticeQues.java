public class PracticeQues {

     // Swap two numbers without a third variable using XOR (^)
     static void swapNo(int a, int b) {
          System.out.println("Before swapping: " + a + ", " + b);
          a = a ^ b; 
          b = a ^ b; 
          a = a ^ b; 
          System.out.println("After swapping: " + a + ", " + b);
     }

     // Add 1 to an integer using bitwise NOT (~)
     // ~n equals -(n + 1) in two's complement, so -~n equals n + 1
     static void addOne(int n) {
          System.out.println(-~n);
     }

     // Currently loops over all uppercase letters 'A'–'Z'
     // bitwise OR with ' ' (ASCII 32 / 0x20) sets bit 5 to convert uppercase to
     // lowercase
     static void upperToLower() {
          for (char ch = 'A'; ch <= 'Z'; ch++) {
               System.out.print((char) (ch | ' '));
          }
          System.out.println(); // move to next line after printing alphabet
     }

     public static void main(String[] args) throws Exception {
          swapNo(5, 10);
          addOne(10);
          upperToLower();
     }
}
