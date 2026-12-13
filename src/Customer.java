import java.util.ArrayList;

public class Customer extends UserInfo {
    private ArrayList<Bread> cart = new ArrayList<>(); 

    public Customer(String userName, String userPassword, String name, String lastName, String userDOB) {
        super(userName, userPassword, name, lastName, userDOB);
        this.type = "Customer";
    }

    @Override
    protected String getUserType() {
        return type;
    }


}