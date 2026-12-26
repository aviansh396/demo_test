import java.util.Scanner;
public class Input {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); //Scanner
        System.out.println("Please Enter your name: "); 
        String name =  sc.nextLine(); // Taking String as input
        System.out.println("Please enter your age:  ");
        int age = sc.nextInt(); //Taking integer as input 
        System.out.println("Plase Enter your height: ");
        float height = sc.nextFloat(); //Taking decimal as input 
        System.out.println("Please enter your garde: ");
        char grade = sc.next().charAt(0);
        sc.close();

        System.out.println("Hello and welcome\n"+name);
        System.out.println("Your age: "+age);
        System.out.println("Your height is: "+height);
        System.out.println("Your garde is : "+ grade);
    }
}
