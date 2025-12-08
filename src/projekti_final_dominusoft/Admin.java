
package projekti_final_dominusoft;


public class Admin extends User {

    public Admin(String name, String surname, String username, String password) {
        super(name, surname, username, password);
    }
    
       @Override
    public boolean authenticate(String password) {
      return getPassword().equals(password);
    }
    
    public void accessControlPanel() {
        System.out.println("Accessing admin control pannel");
    }
    
}
