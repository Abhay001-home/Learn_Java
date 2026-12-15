public class abStraction8 {
     public static void main(String[] args) {
          // Creates a Horse object. Java runs the Animal constructor first, then the Horse constructor.
          Horse h = new Horse();
          h.eat();
          h.walk();

          // Creates a Chicken object and runs its inherited and overridden methods
          Chicken c = new Chicken();
          c.eat();
          c.walk();

          Queen q = new Queen();
          q.moves();

          King k = new King();
          k.moves();

          Omnivore bear = new Omnivore();
          bear.eatPlants();
          bear.eatMeat();

          // Polymorphism with interfaces: treat the same Omnivore object
          // specifically as a Herbivore or Carnivore when only that role is needed
          Herbivore plantEater = bear;
          plantEater.eatPlants();

          Carnivore meatEater = bear;
          meatEater.eatMeat();
     }
}

// ABSTRACT class: a blueprint that cannot be instantiated directly (you cannot write "new Animal()").
// It can have normal methods, fields, constructors, and abstract methods.
abstract class Animal {
     String color;

     // Abstract classes can have constructors! They run automatically when a child
     // object is created to set up starting values (like giving every new Animal a default "brown" color).
     Animal() {
          color = "brown";
     }

     // Concrete (normal) method: shared behavior that child classes inherit as-is.
     void eat() {
          System.out.println("eating...");
     }

     // Abstract method: has no body here—just a rule saying every non-abstract child
     // class must provide its own walk() implementation.
     abstract void walk();
}

class Horse extends Animal {
     // Takes a new color argument and prints it (note: this does not update the
     // inherited "color"
     // field unless you write `this.color = color;`).
     void changeColor(String color) {
          color = "white";
          System.out.println(color);
     }

     // Required implementation of Animal's abstract walk() method.
     @Override
     void walk() {
          System.out.println("Horse moving on 4 legs...");
     }
}

class Chicken extends Animal {
     // Updates the inherited "color" field from Animal to "yellow".
     void changeColor() {
          color = "yellow";
     }

     // Required implementation of Animal's abstract walk() method for Chicken.
     @Override
     void walk() {
          System.out.println("Chicken Moving on 2 legs...");
     }
}

// Not 100% abstraction because Animal also has a concrete method (eat()) and a field/constructor,


// Interface: a contract that defines what methods a class must have, without writing the code inside.
// By default, interface methods like moves() are public and abstract.
interface ChessPlayer {
     void moves();
}

// "implements" means Queen agrees to follow the ChessPlayer contract and define
// moves().
class Queen implements ChessPlayer {
     // Must be "public" because interface methods are implicitly public, and overriding
     // cannot reduce visibility (cannot be package-private or private).
     @Override
     public void moves() {
          System.out.println("QUEEN moves in UP, DOWN, LEFT, RIGHT, DIAGONAL () in all 4 directions");
     }
}

class King implements ChessPlayer {
     @Override
     public void moves() {
          System.out.println("KING moves in UP, DOWN, LEFT, RIGHT, DIAGONAL (by 1 step) in all 4 directions");
     }
}

class Rook implements ChessPlayer {
     @Override
     public void moves() {
          System.out.println("ROOK moves in UP, DOWN, LEFT, RIGHT");
     }
}

// defines a contract for eating plants
interface Herbivore {
     void eatPlants();
}

// defines a contract for eating meat
interface Carnivore {
     void eatMeat();
}

// A single class can implement MULTIPLE interfaces (Java's way of supporting multiple inheritance of type without constructor/state ambiguity).
// Because Omnivore implements both Herbivore and Carnivore, it must provide
// public implementations for both eatPlants() and eatMeat().
class Omnivore implements Herbivore, Carnivore {
     @Override
     public void eatPlants() {
          System.out.println("Omnivore eats plants, fruits, and vegetables.");
     }

     @Override
     public void eatMeat() {
          System.out.println("Omnivore eats meat and fish.");
     }
}