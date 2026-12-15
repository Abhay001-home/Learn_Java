public class introOOPS1 {
     public static void main(String[] args) {
          Pen p1 = new Pen();
          p1.setColor("Blue");
          System.out.println(p1.getColor());
          p1.setColor("Green");
          System.out.println(p1.getColor());
          p1.setTip(10);
          System.out.println(p1.getTip());

          // Constructors & object fields: parameterized and default constructors
          Student1 p = new Student1("Abhay");
          System.out.println(p.name);

          Student1 np = new Student1();
          System.out.println(np.name);

          Student1 s1 = new Student1();
          s1.name = "Abhay Kumar Verma";
          s1.roll = 123;
          s1.password = "abcd";
          s1.marks = new int[] { 54, 42, 84 };
          for (int i = 0; i < s1.marks.length; i++) {
               System.out.println(s1.marks[i]);
          }
     }
}

class Pen {
     private String color;
     private int tip;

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
     String name;
     int roll;
     String password;
     int[] marks;

     // Default constructor
     Student1() {
          this.name = "Unknown";
     }

     // Parameterized constructor
     Student1(String name) {
          this.name = name;
     }
}