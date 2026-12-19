public abstract class UserData {
    private String userName;
    private String name;
    private String lastName;
    private String userPassword;
    private String userDOB;
    protected String type;

    public UserData(String userName, String userPassword, String name, String lastName, String userDOB) {
        this.userName = userName;
        this.userPassword = userPassword;
        this.name = name;
        this.lastName = lastName;
        this.userDOB = userDOB;
        
    }
    
    public abstract void setUserType(String uType);

    public abstract String getUserType();

    public String getUserDOB() {
        return userDOB;
    }

    public String getUserpassword() {
        return userPassword;
    }
    
    public String getUserName() {
        return userName;
    }

    @Override
    public String toString() {
        return type + ", " + userName + ", " + userPassword + ", " + name + ", " + lastName + ", " + userDOB;
    }

}
