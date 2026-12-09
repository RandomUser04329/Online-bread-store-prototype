import java.io.*;

public class Main {
    public static void main(String[] args) {
        MethodRunner key = new MethodRunner();

        try {
            UserInfo u1 = key.CheckFileForLogins();
            Customer c;

            if (u1 instanceof Customer) {
                c = u1;
            }
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}