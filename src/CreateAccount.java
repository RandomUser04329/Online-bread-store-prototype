import java.io.*;
import java.util.Scanner;

public class CreateAccount {
    private static String userName;
    private static String pw;
    private static String name;
    private static String lastName;
    private static String dateOfBirth;

    public static String createDateOfBirth(Scanner input) {
        String dateOfBirth = "";

        return dateOfBirth;
    }

    public static String createLastName(Scanner input) {
        String lastName = "";

        return lastName;
    }

    public static String createName(Scanner input) {
        String name = "";

        return name;
    }

    public static String createPW(Scanner input) {
        String pw = "";

        return pw;
    }

    public static String createUsername(Scanner input) {
        String userName = "";

        return userName;
    }
    
    public static void createAccountOperation(Scanner input) {
        boolean accountCreated = false; 
        String inputStr = "";

        while (accountCreated == false) {
            if (userName.equals("")) {
                userName = createUsername(input);
            }
            else if (pw.equals("")) {
                pw = createPW(input);
            }
            else if (name.equals("")) {
                name = createName(input);
            }
            else if (lastName.equals("")) {
                lastName = createLastName(input);
            }
            else if (dateOfBirth.equals("")) {
                dateOfBirth = createDateOfBirth(input);
            }
        }

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            runner.fillListWithLogins();
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        

        
    }
}
