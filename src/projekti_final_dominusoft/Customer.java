
package projekti_final_dominusoft;


public class Customer extends User{
    private String email;
    public Customer(String name, String surname, String username, String password, String email) {
        super(name, surname, username, password);
        this.email = email;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
    
    public String getEmail () {
        return email;
    }
    
     @Override
    public boolean authenticate(String password) {
      return getPassword().equals(password);
    }
    
    public void accessCustomerPanel() {
        System.out.println("Main product page");
    }
    
}
