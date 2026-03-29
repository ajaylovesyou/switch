import java.nio.charset.StandardCharsets;
import java.util.Scanner;
public class FindOutTheTypeOfWebsite {
    static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
//        find out the website type from the url :
        System.out.print("Please Enter the website url: ");
        String website = sc.next();
        if ( website.endsWith(".org")){
            System.out.println("This is an organizational website !");

        }
        else if (website.endsWith(".com")){
            System.out.println("Its an commercial website!");

        }
        else if ( website.endsWith(".in")){
            System.out.println("This is an Indian website !");

        }
        String name = new String("ajay  kushwaha");
        System.out.println(name));

    }
}
