public class consTructor5 {
     public static void main(String[] args) {
          Student s1 = new Student();
          s1.name = "Alex";
          s1.roll = 3;
          s1.password = "Alex@123";
          s1.marks[0] = 100;
          s1.marks[1] = 90;
          s1.marks[2] = 85;

          // Copies fields from s1; password is not copied and s2 starts with shared marks
          Student s2 = new Student(s1);
          s2.password = "Hey@123";

          // Direct write to s1.marks[2] bypasses setMark(), so s2 still sees the shared
          // array change
          s1.marks[2] = 100;

          for (int i = 0; i < s1.marks.length; i++) {
               System.out.println(s2.marks[i]); // Prints: 100, 90, 100
          }

          // Use setMark() when you want lazy copy-on-write to clone before modifying
          // s1.setMark(2, 95);
     }
}

class Student {
     String name;
     int roll;
     String password;
     int[] marks;
     private boolean sharedMarks; // Tracks whether marks may be shared with another copy

     // Shallow copy constructor: shares the same marks array reference
     // Student(Student s1) {
     // this.name = s1.name;
     // this.roll = s1.roll;
     // this.marks = s1.marks;
     // }

     // Deep copy constructor: allocates a brand-new marks array and copies each
     // value
     // Student(Student s1) {
     // this.name = s1.name;
     // this.roll = s1.roll;
     // this.marks = new int[s1.marks.length];
     // for (int i = 0; i < s1.marks.length; i++) {
     // this.marks[i] = s1.marks[i];
     // }
     // }

     // Lazy copy (copy-on-write): shares marks initially and clones only before a
     // write via setMark()
     Student(Student s1) {
          this.name = s1.name;
          this.roll = s1.roll;
          this.marks = s1.marks;
          this.sharedMarks = true;
          if (s1.marks != null) {
               s1.sharedMarks = true;
          }
     }

     Student() {
          System.out.println("Non-parameterized constructor called...");
          marks = new int[3]; // Allocate array before main accesses marks[0..2]
          sharedMarks = false;
     }

     Student(String name) {
          this.name = name;
          System.out.println("Parameterized constructor called...");
          marks = new int[3];
     }

     Student(int roll) {
          this.roll = roll;
          marks = new int[3];
     }

     // Clones marks on first write if shared so updates stay isolated
     void setMark(int index, int value) {
          if (sharedMarks && marks != null) {
               marks = marks.clone();
               sharedMarks = false;
          }
          marks[index] = value;
     }
}

// shallow copy: no new array gets created; only references are shared
// deep copy: a new array is created, so changes do not reflect in the other object
// lazy copy: Lazy copy (often called copy-on-write) combines shallow copy and
// deep copy: it starts like a shallow copy (sharing the underlying data) and delays making a deep copy until someone actually modifies the data.
// destructors: Java does not have destructors like C++ (~ClassName()). Instead,
// the JVM's Garbage Collector (GC) automatically frees heap memory for objects
// that are no longer reachable.