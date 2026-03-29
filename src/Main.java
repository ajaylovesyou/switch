import java.util.Scanner;

class Elseif{
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter Your Age : ");
        int age = sc.nextInt();

//      this is called if else if ledder :
        if ( age > 56 ){
            System.out.println("You are experieanced !");
        }
        else if (age > 46){
            System.out.println("You are semi-experienced !");

        }
        else if (age > 36){
            System.out.println("you are semi-semi-experienced !");

        }
        else {
            System.out.println("You are not experienced !");
        }
    }
}

