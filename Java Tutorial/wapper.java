public class wapper {
    public static void main(){
        /*Wapper class means to convet primitive datatype to object and the method by which it is done is
        classed autoboxing.*/
        int number = 10; //This a primitive datatype 
        Integer number2 = number; //Autoboxing --> The primitive datatype number is conveted to an object.

        System.out.println(number2);
        
        int number3 = number2;  //Autounboking --> Convert object to a primitive datatype.


    }
}
