import java.util.Scanner;
public class QuestionNo3 {
    static void main(String[] args) {
//        3. calculate Income tax paid by an employee to the government
//        as per the salary mentioned below
        Scanner sc = new Scanner(System.in);
        float tax = 0;



        float salary = sc.nextFloat();
        if ( salary <= 2.5){
            tax = tax + 0;

        }
       else if ( salary > 2.5f && salary <= 5f){
            tax = tax + 0.05f*( salary - 2.5f);

        }
       else if ( salary > 5f && salary < 10f)
        {
           tax = tax + 0.05f * ( 5.0f -  2.5f);
           tax = tax + 0.2F * (salary - 5f);


        }
       else if ( salary > 10.0f){
           tax = tax + 0.05f * (5.0f-2.5f);
           tax = tax + 0.05f * (10.0f-5f);
           tax = tax + 0.05f * (salary-10.0f);

        }
        System.out.println("The total tax paid by the employee is :" + tax);




    }
}
