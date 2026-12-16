import java.util.ArrayList;

public class Customer extends UserData {
    private ArrayList<Bread> cart = new ArrayList<>();

    public Customer(String userName, String userPassword, String name, String lastName, String userDOB) {
        super(userName, userPassword, name, lastName, userDOB);
        this.type = "Customer";
    }

    @Override
    public void setUserType(String uType) {
        type = uType;
    }

    @Override
    public String getUserType() {
        return type;
    }


}