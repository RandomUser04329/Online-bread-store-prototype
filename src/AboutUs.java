import java.io.*;
import java.util.Scanner;

public class AboutUs {

    private static void AboutUsPagePrint() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("AboutUsPrintFile.txt"));

        while (br.ready()) {
            System.out.println(br.readLine());
        }

        System.out.println("Enter q to go back.");

    }


    public static void AboutUsPage(Scanner i) throws IOException {
        boolean done = false;
        String temp = "";

        while (done == false) {
            AboutUsPagePrint();
            temp = i.next();

            if (temp.trim().equalsIgnoreCase("q")) {
                done = true;
                break;
            }
            else {
                System.out.println("Error: Wrong input, try again.");
                temp = "";
            }
        }

    }
}