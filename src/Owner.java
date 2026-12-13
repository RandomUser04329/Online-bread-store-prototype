import java.util.ArrayList;

public class Owner extends UserInfo {
    private ArrayList<Customer> allCustomers = new ArrayList<>();

    public Owner(String userName, String userPassword, String name, String lastName, String userDOB) {
        super(userName, userPassword, name, lastName, userDOB);
        this.type = "Owner";
    }

    @Override
    protected String getUserType() {
        return type;
    }

}