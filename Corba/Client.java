import EchoApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

public class Client {

    public static void main(String args[]) {

        try {

            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            Echo href = EchoHelper.narrow(
                    ncRef.resolve_str("ECHO-SERVER"));

            String response = href.echoString();

            System.out.println("Server Response: " + response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}