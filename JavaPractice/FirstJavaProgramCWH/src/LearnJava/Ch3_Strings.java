package LearnJava;

import java.util.Scanner;

public class Ch3_Strings {
    public static void main(String[] args) {

       // String name = new String("Harry"); // here String is a class, and we are creating object of the string class

        /*String name = "Harry"; // String can be used as a data type
        System.out.print("The name is: ");
        System.out.print(name);*/

       /* int a = 6;
        float b = 5.6454f;
        System.out.printf("The value of a is %d and value of b is %8.2f", a,b);// %.2 means i want to show only 2 decimals and 8 means it's counting space and took 8 place after is
        System.out.format("The value of a is %d and value of b is %f", a,b); //  %d we use for int and %f for float*/

        // User Input

        Scanner sc = new Scanner(System.in);
       // String st = sc.next(); // next() takes only first word of the entered string
        String st = sc.nextLine(); // nextLine() print the complete string entered as input
        System.out.println(st);
    }
}
