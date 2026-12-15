public class getAndSet3 {
     public static void main(String[] args) {
          // Creates a Pen object in heap memory; 'p1' stores its reference in stack
          // memory
          Pen p1 = new Pen();

          p1.setColor("Blue");
          System.out.println(p1.getColor());

          p1.setColor("Green"); // Updates the existing color value
          System.out.println(p1.getColor());

          p1.setTip(10);
          System.out.println(p1.getTip());
     }
}

class Pen {
     // Private fields: can only be accessed directly inside the Pen class
     private String color;
     private int tip;

     // Setter: assigns the parameter 'color' to the object's field 'this.color'
     void setColor(String color) {
          this.color = color;
     }

     // Getter: returns the current value of 'color'
     String getColor() {
          return this.color;
     }

     // 'this' distinguishes the object's field (this.tip) from the parameter (tip)
     void setTip(int tip) {
          this.tip = tip;
     }

     // Getter: returns the current value of 'tip'
     int getTip() {
          return this.tip;
     }
}