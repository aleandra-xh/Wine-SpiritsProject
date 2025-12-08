
package projekti_final_dominusoft;

public class TestMain {
    public static void main(String[] args) {
    User user = new Customer("Alea", "Hysi", "alea111", "alea123", "alea@gmail.com");

    if (user instanceof Customer) {
        Customer c = (Customer) user;
        System.out.println("Email i klientit: " + c.getEmail());
    }

    System.out.println("Authentication success: " + user.authenticate("alea123"));

       new LogInPage(); 
  }    
}
