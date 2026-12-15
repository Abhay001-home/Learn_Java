public class accessModifier2 {
     public static void main(String[] args) {

          // Creating an object 'myAcc' from the BankAccount blueprint
          BankAccount myAcc = new BankAccount();

          myAcc.username = "Alex";
          System.out.println("Username: " + myAcc.username);

          // Trying to access a PRIVATE variable directly -> FAILS (Compiler Error)!
          // Uncommenting the line below will give an error because 'oldPassword' is private:
          // myAcc.oldPassword = "Alex";

          myAcc.setPass("Alex");
     }
}

// A separate blueprint class for bank accounts
class BankAccount {
     public String username;
     private String oldPassword;

     // PUBLIC SETTER METHOD: Acts as a controlled gatekeeper to safely update
     // 'oldPassword'
     public void setPass(String newPassword) {
          // Inside the same class, accessing 'oldPassword' is allowed
          oldPassword = newPassword;
          System.out.println("Password updated");
     }
}