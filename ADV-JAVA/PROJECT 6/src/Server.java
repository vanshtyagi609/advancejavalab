import java.rmi.Naming;

public class Server {
    public static void main(String[] args) {
        try {
            AddImpl obj = new AddImpl();
            Naming.rebind("AddService", obj);
            System.out.println("Server is ready...");
        } catch (Exception e) {
            System.out.println("Server exception: " + e);
        }
    }
}