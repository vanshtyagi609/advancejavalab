import java.rmi.Naming;

public class client {
    public static void main(String[] args) {
        try {
            AddInterface obj = (AddInterface) Naming.lookup("rmi://localhost/AddService");

            int result = obj.add(5, 3);
            System.out.println("Sum = " + result);
        } catch (Exception e){
            System.out.println("Client exception: " + e);
        }
    }
}
