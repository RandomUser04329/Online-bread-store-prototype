import java.io.*;

public class Main {
    public static void main(String[] args) {
        Boolean userFound = false;
        MethodRunner key = new MethodRunner();
        

        while (userFound == false) {
            try {
                UserInfo u1 = key.CheckFileForLogins();
                Customer c;

                if (u1 instanceof Customer) {
                    c = (Customer) u1;
                }
            }
            catch (IOException e) {
                System.out.println(e.getMessage());
            } 
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        if (userFound == true) {

        }
    }
    
}