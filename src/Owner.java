import java.util.ArrayList;

public class Owner extends UserData {
    private ArrayList<Customer> allCustomers = new ArrayList<>();

    public Owner(String userName, String userPassword, String name, String lastName, String userDOB) {
        super(userName, userPassword, name, lastName, userDOB);
        
    }

    @Override 
    public void setUserType(String uType) {
        this.type = uType;
    }

    @Override
    public String getUserType() {
        return type;
    }

}