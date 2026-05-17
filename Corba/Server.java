import EchoApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;

public class Server {

    public static void main(String args[]) {

        try {

            ORB orb = ORB.init(args, null);

            POA rootpoa = POAHelper.narrow(
                    orb.resolve_initial_references("RootPOA"));

            rootpoa.the_POAManager().activate();

            EchoServer server = new EchoServer();

            org.omg.CORBA.Object ref =
                    rootpoa.servant_to_reference(server);

            Echo href = EchoHelper.narrow(ref);

            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            NameComponent path[] =
                    ncRef.to_name("ECHO-SERVER");

            ncRef.rebind(path, href);

            System.out.println("Server ready and waiting...");

            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}