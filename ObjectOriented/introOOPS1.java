public class IntroOOPS1 {
     public static void main(String[] args) {
          // Instantiate a Pen object on the heap
          Pen p1 = new Pen();
          p1.setColor("Blue");
          System.out.println(p1.getColor());

          // Overwrite the color field through the setter
          p1.setColor("Green");
          System.out.println(p1.getColor());

          p1.setTip(10);
          System.out.println(p1.getTip());

          // Calls the parameterized constructor Student1(String)
          Student1 p = new Student1("Alex");
          System.out.println(p.name);

          // Calls the no-arg/default constructor Student1(), setting name to "Unknown"
          Student1 np = new Student1();
          System.out.println(np.name);

          // Populate fields on a new Student1 instance
          Student1 s1 = new Student1();
          s1.name = "Alex Pandian";
          s1.roll = 123;
          s1.password = "abcd";

          // 'marks' is a reference to an int array stored on the heap
          s1.marks = new int[] { 54, 42, 84 };
          for (int i = 0; i < s1.marks.length; i++) {
               System.out.println(s1.marks[i]);
          }
     }
}

class Pen {
     // Private fields enforce encapsulation; accessed only via getters/setters
     private String color;
     private int tip;

     // 'this.color' refers to the instance field; 'color' is the method parameter
     void setColor(String color) {
          this.color = color;
     }

     String getColor() {
          return this.color;
     }

     // 'this' distinguishes the instance variable 'tip' from the parameter 'tip'
     void setTip(int tip) {
          this.tip = tip;
     }

     int getTip() {
          return this.tip;
     }
}

class Student1 {
     // Package-private (default) access: accessible within the same package
     String name;
     int roll;
     String password;
     int[] marks;

     // Constructor overloading: same constructor name, different parameter lists
     Student1() {
          this.name = "Unknown";
     }

     Student1(String name) {
          this.name = name;
     }
}
