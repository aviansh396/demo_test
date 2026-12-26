package Practice;
import java.util.Scanner;
public class q3 {
    public static void main(String[] args){
        /*Write a Java program that:
        Takes marks (0–100) as input
        Prints grade:
        A → 90–100
        B → 75–89
        C → 50–74
        Fail → below 50 */

        System.out.println("Enter your marks: ");
        Scanner sc =  new Scanner(System.in);
        int marks = sc.nextInt();
        sc.close();

        //Error handling
        if (marks>100 || marks<0){
            System.out.println("Invalid Input");
            System.exit(1);
        }
        //condition
        if (marks<=90){
            
            System.out.println();
        }


    }   
}
