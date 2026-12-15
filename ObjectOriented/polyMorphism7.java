public class polyMorphism7 {
     public static void main(String[] args) {
          
          Calculator c = new Calculator();
          System.out.println("sum of integer: " + c.sum(5, 9));
          System.out.println("sum of float: " + c.sum((float) 5.0, (float) 9.0));
          System.out.println("sum of integer returned as float: " + c.sum(5, 9, 3));

          // Make a Deer object and call its eat() method -> prints "Deer eating..."
          Deer d = new Deer();
          d.eat();
     }
}

// Compile-time polymorphism (Method Overloading):
// Same method name ("sum"), different parameters.
// Java decides which one to use while compiling your code.
class Calculator {
     int sum(int a, int b) {
          return a + b;
     }

     float sum(float a, float b) {
          return a + b;
     }

     float sum(int a, int b, int c) {
          return a + b + c;
     }
}

// Runtime polymorphism (Method Overriding):
// A child class (Deer) replaces a method from its parent class (Animal) with
// its own version.
class Animal {
     // Default behavior for an Animal
     void eat() {
          System.out.println("Eating...");
     }
}

class Deer extends Animal {
     // Custom behavior for a Deer (replaces Animal's eat() for Deer objects)
     @Override
     void eat() {
          System.out.println("Deer eating...");
     }
}