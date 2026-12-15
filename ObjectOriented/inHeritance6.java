public class inHeritance6 {
     public static void main(String[] args) {
          // Fish inherits eat() and breathe() from Vertebrate and adds swim()
          Fish whale = new Fish("Blue", 2);
          whale.eat();
          whale.swim();

          // Dog -> Mammal -> Vertebrate shows multilevel inheritance
          Dog pluto = new Dog("Brown", 4, "German Shepherd");
          pluto.breathe();
          System.out.println(pluto.getBreed() + " (" + pluto.getLegs() + " legs)");
          pluto.eat(); // Inherited from Vertebrate
          pluto.performTrick(); // Defined by Trainable interface
     }
}

// Capability interface added for hybrid inheritance
interface Trainable {
     void performTrick();
}

// Base (parent) class for shared vertebrate behavior and state
class Vertebrate {
     private String color; // Hidden field accessed via getter

     Vertebrate(String color) {
          this.color = color;
     }

     String getColor() {
          return color;
     }

     void eat() {
          System.out.println("eats");
     }

     void breathe() {
          System.out.println("breathes");
     }
}

// Hierarchical inheritance: Mammal also extends Vertebrate directly
class Mammal extends Vertebrate {
     private int legs;

     Mammal(String color, int legs) {
          super(color); // Passes color up to Vertebrate
          this.legs = legs;
     }

     int getLegs() {
          return legs;
     }
}

// Hierarchical inheritance: Fish extends Vertebrate directly
class Fish extends Vertebrate {
     private int fins;

     Fish(String color, int fins) {
          super(color); // Calls Vertebrate(String) first
          this.fins = fins;
     }

     int getFins() {
          return fins;
     }

     void swim() {
          System.out.println("swims");
     }
}

// Multilevel inheritance: Dog extends Mammal, inheriting Vertebrate members too
// Combines multilevel class inheritance (Mammal -> Vertebrate) with Trainable
class Dog extends Mammal implements Trainable {
     private String breed;

     Dog(String color, int legs, String breed) {
          super(color, legs); // Passes color and legs up to Mammal(String, int)
          this.breed = breed;
     }

     String getBreed() {
          return breed;
     }

     @Override
     public void performTrick() {
          System.out.println(breed + " sits on command");
     }
}
