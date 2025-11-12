package JavaQuestionsPractice;

import java.util.Scanner;


//Print an Integer (Entered by the User)
public class PrntIntegerUserInput {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number");
        int num = sc.nextInt();
        System.out.println("You entered: " + num);
    }
}
