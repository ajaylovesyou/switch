import java.time.Year;
import java.util.Scanner;
public class LeapYearOrNot {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Year = sc.nextInt();
//        Find Out the Entered year is leap Year Or Not !?

        if (Year % 4 == 0 && Year % 100 != 0|| Year % 400 == 0)
        {
            System.out.println("The Entered year is Leap Year !");

        }
    else{
            System.out.println("The entered year is not a leap year!");
        }

    }
}