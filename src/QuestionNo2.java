import java.util.Scanner;
public class QuestionNo2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter your Sub1 Marks : ");
        float sub1 = sc.nextFloat();
        System.out.println("Please Enter your Sub2 Marks : ");
        float sub2 = sc.nextFloat();
        System.out.println("Please Enter your Sub3 Marks : ");
        float sub3 = sc.nextFloat();

        float  sum = sub1 + sub2 + sub3;
        double percentage = (sum / 300.0 )* 100;

        System.out.println("The total marks : "+ sum + " Out of 300");
        System.out.println("Total percentage You got "+ percentage +" %");
        if ( sum >= 40 && sub1 >= 33 && sub2 >= 33 && sub3>= 33)
        {
            System.out.println("Congratulations , you have been pramoted !");
        }
        else
        {
            System.out.println("Sorry , you have not been pramoted. please try again  ");
        }



    }
}
