package Practice;
import java.util.Scanner;
public class q2 {
    public static void main(String[] args){
        /*Write a Java program that:
        Takes age as input
        Prints:
        "Child" if age < 13
        "Teenager" if age is 13–19
        "Adult" if age ≥ 20 */
        System.out.println("Please enter your age: ");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        //Condition
        if (age<13){
            System.err.println("Child");
        }
        else if(age>=13 && age<=19){
            System.out.println("Teenager");
        }
        else{
            System.out.println("Adult");
        }

    }
}
