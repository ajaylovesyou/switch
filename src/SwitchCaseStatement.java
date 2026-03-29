import java.util.Scanner;
public class SwitchCaseStatement {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        switch (age){
            case 1 :
                System.out.println("mond");
                break;

            case 2 :
                System.out.println("tues");
                break;

            case 3 :
                System.out.println("wed");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sudan ");
                break;
            default:
                System.out.println("invalid value !");

        }



    }
}
