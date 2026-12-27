import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class CreateAccount {
    private static String userName = "";
    private static String pw = "";
    private static String name = "";
    private static String lastName = "";
    private static String dateOfBirth = "";

    private static void createDateOfBirth(Scanner input) throws Exception {
        String udateOfBirth = "";

        while (udateOfBirth.equals("")) {
            System.out.print("Enter your DOB(Format: 00/00/0000): ");
            udateOfBirth = input.next();
            
            int indexOfFirstSlash = udateOfBirth.indexOf("/");
            int indexOfLastSlash = udateOfBirth.lastIndexOf("/");

            String month = udateOfBirth.substring(0, indexOfFirstSlash);
            if (month.startsWith("0")) {
                month = month.substring(0 + 1);
            }

            String day = udateOfBirth.substring(indexOfFirstSlash + 1, indexOfLastSlash);
            if (day.startsWith("0")) {
                day = day.substring(0 + 1);
            }
            
            String year = udateOfBirth.substring(indexOfLastSlash + 1);
            LocalDate currentDate = LocalDate.now();

            if (udateOfBirth.length() > 10) {
                System.out.println("Incorrect date. Try again");
                udateOfBirth = "";
                continue;
            }

            if (Integer.parseInt(month) < 1 || Integer.parseInt(month) > 12) {
                System.out.println("Incorrect month time. Try again.");
                udateOfBirth = "";
                continue;
            }
            if (Integer.parseInt(day) > 31 || Integer.parseInt(day) < 1) {
                System.out.println("Incorrect day time. Try again.");
                udateOfBirth = "";
                continue;
            }
            if (Integer.parseInt(year) < 1940 || Integer.parseInt(year) > currentDate.getYear()) {
                System.out.println("Incorrect year time. Try again.");
                udateOfBirth = "";
                continue;
            }
            else {
                dateOfBirth = udateOfBirth;
            }
        }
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
        int specialCharCount = 0;
        int upperCaseCharCount = 0;
        int numberCharCount = 0;
        int i;

        while (newpw.equals("")) {
            System.out.print("Enter a password\n(Preferebly a length of 8 or more, atleast 1 special character or more, 1 Uppercase letter, 1 number)): ");
            newpw = input.next();
        
            if (newpw.length() < 8) {
                System.out.println("Password is not of length 8 or more. Try again.");
                newpw = "";
                continue;
            }

            for (i = 0; i < newpw.length(); i++) {
                if (Character.isUpperCase(newpw.charAt(i))) {
                    upperCaseCharCount++;
                    continue;
                }

                if (Character.isLetterOrDigit(newpw.charAt(i))) {
                    specialCharCount++;
                    continue;
                }
                
                if (Character.isDigit(newpw.charAt(i))) {
                    numberCharCount++;
                    continue;
                }

                if (i == newpw.length() - 1) {
                    if (upperCaseCharCount >= 1 && specialCharCount >= 1 && numberCharCount >= 1) {
                        break;
                    }
                    else {
                        System.out.println("Password not unique enough. Try again.");
                        newpw = "";
                        break;
                    }
                }
            }

            for (i = 0; i < custList.size(); i++) {
                String tempUserPW = custList.get(i).getUserpassword();

                if (newpw.equals(tempUserPW)) {
                    System.out.println("Not a secure password. Try again.");
                    newpw = "";
                    break;
                }
                else if (i == custList.size() - 1) {
                    pw = newpw;
                    break;
                }   
            }
        }
    }

    private static void createUsername(Scanner input) throws Exception {
        ArrayList<UserData> custList = runner.getUserList();
        String uName = "";

        while (uName.equals("")) {
            System.out.print("Enter a username: ");
            uName = input.next();

            for (int i = 0; i < custList.size(); i++) {
                String tempUserName = custList.get(i).getUserName();

                if (uName.toLowerCase().equals(tempUserName)) {
                    System.out.println("Username already exists.");
                    uName = "";
                    break;
                }
                else if (i == custList.size() - 1) {
                    userName = uName;
                    break;
                }
        }
        }

    }
    
    public static void createAccountOperation(Scanner input) throws IOException, Exception {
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
                runner.setCurrentActiveUser(c);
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
