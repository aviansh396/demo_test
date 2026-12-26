package Practice;
import java.util.Scanner;
public class q1 {
    public static void main(String[] args){
        /*Write a Java program that:
        Takes an integer as input
        Prints "Positive" if the number is greater than 0
        Otherwise prints "Not Positive" */

        System.out.print("Enter a number: ");
        Scanner sc =  new Scanner(System.in);
        int num = sc.nextInt();

        if(num>0){
            System.out.println("The give number "+num+" is positive number.");
        }
        else if(num<0){
            System.out.println("The give number "+num+" is negative number.");
        }
        else{
            System.out.println("The give number "+num+" is Zero.");
        }


    }

}
