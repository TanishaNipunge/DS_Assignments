import EchoApp.EchoPOA;
import java.util.Scanner;

public class EchoServer extends EchoPOA {

    public String echoString() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");

        String str = sc.nextLine();

        return str.toLowerCase();
    }
}