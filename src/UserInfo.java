public abstract class UserInfo {
    protected String userName;
    protected String name;
    protected String lastName;
    private String userPassword;
    protected String userDOB;

    public UserInfo(String userName, String userPassword, String name, String lastName, String userDOB) {
        this.userName = userName;
        this.userPassword = userPassword;
        this.name = name;
        this.lastName = lastName;
        this.userDOB = userDOB;
    }

    protected String getUserDOB() {
        return userDOB;
    }

    protected String getUserpassword() {
        return userPassword;
    }
   
    protected String getUserName() {
        return userName;
    }

    @Override
    public String toString() {
        return userName + " " + name + " " + lastName + " " + userDOB;
    }

}
