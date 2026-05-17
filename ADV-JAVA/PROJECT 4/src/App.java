
import java.net.*;
class A{
    public static void main(String[] args) throws Exception{
        InetAddress ip=InetAddress.getLocalHost();
        System.out.println(ip);
    }
}

class B{
    public static void main(String[] args)throws Exception {
    InetAddress ip=InetAddress.getLocalHost();
        System.out.println("Host Name="+ip.getHostName());
        System.out.println("Host address="+ip.getHostAddress());
        
    }
}

class C{
    public static void main(String[] args)throws Exception {
        InetAddress ip =InetAddress.getByName("www.google.com");
        System.out.println(ip);

}
}