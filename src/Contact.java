import java.io.*;
import java.util.Scanner;

public class Contact {

    private static void ContactPagePrint() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("ContactInfoFile.txt"));

        while (br.ready()) {
            System.out.println(br.readLine());
        }

        System.out.println("Enter q to go back.");
    }

    public static void ContactPage(Scanner i) throws IOException {
        String temp = "";
        boolean stop = false;

        while (stop == false) {
            ContactPagePrint();
            temp = i.next();

            if (temp.trim().equalsIgnoreCase("q")) {
                stop = true;
                break;
            }
            else {
                System.out.println("Error. Wrong input. Try again");
            }
            
        }

    }
}