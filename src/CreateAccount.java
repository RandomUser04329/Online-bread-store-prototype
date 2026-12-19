import java.io.*;
import java.util.*;

public class CreateAccount {
    private static String userName = "";
    private static String pw = "";
    private static String name = "";
    private static String lastName = "";
    private static String dateOfBirth = "";

    private static void createDateOfBirth(Scanner input) {
        String udateOfBirth = "";
        System.out.print("Enter your DOB(Format: 00/00/0000): ");
        udateOfBirth = input.next();
        dateOfBirth = udateOfBirth;
    }

    private static void createLastName(Scanner input) {
        String ulastName = "";
        System.out.print("Enter your last name: ");
        ulastName = input.next();
        lastName = ulastName;
    }

    private static void createName(Scanner input) {
        String uname = "";
        System.out.print("Enter your first name: ");
        uname = input.next();
        name = uname;
    }

    private static void createPW(Scanner input) throws Exception {
        ArrayList<UserData> custList = runner.getUserList();
        String newpw = "";
        System.out.print("Enter a password: ");
        newpw = input.next();

        for (int i = 0; i < custList.size(); i++) {
            String tempUserPW = custList.get(i).getUserpassword();

            if (newpw.equals(tempUserPW)) {
                throw new Exception("Password already exists.");
            }
            else if (i == custList.size() - 1) {
                pw = newpw;
                break;
            }
        }
    }

    private static void createUsername(Scanner input) throws Exception {
        ArrayList<UserData> custList = runner.getUserList();
        String uName = "";

        System.out.print("Enter a username: ");
        uName = input.next();

        for (int i = 0; i < custList.size(); i++) {
            String tempUserName = custList.get(i).getUserName();

            if (uName.toLowerCase().equals(tempUserName)) {
                throw new Exception("Username already exists.");
            }
            else if (i == custList.size() - 1) {
                userName = uName;
                break;
            }
        }
    }
    
    public static void createAccountOperation(Scanner input) throws IOException, Exception {
        ArrayList<UserData> custList = runner.getUserList();
        boolean accountCreated = false; 

        while (accountCreated == false) {
            if (userName.equals("")) {
                createUsername(input);
            }
            else if (pw.equals("")) {
                createPW(input);
            }
            else if (name.equals("")) {
                createName(input);
            }
            else if (lastName.equals("")) {
                createLastName(input);
            }
            else if (dateOfBirth.equals("")) {
                createDateOfBirth(input);
            }
            else {
                Customer c = new Customer(userName, pw, name, lastName, dateOfBirth);
                runner.AddACustomer(c);
                try (BufferedWriter bw = new BufferedWriter(new FileWriter("Login-info.txt", true))) {
                    bw.write(c.toString());
                    bw.newLine();
                }
                System.out.println("Account successfully created!");
                System.out.println("Hello " + userName + "!"); 
                accountCreated = true;
                break;
            }
            
        }
    }
}
