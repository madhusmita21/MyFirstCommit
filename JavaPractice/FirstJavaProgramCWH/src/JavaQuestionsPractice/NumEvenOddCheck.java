package JavaQuestionsPractice;

//Check Whether a Number is Even or Odd

import java.util.Scanner;

public class NumEvenOddCheck {
    public static void main(String[] args) {

        Scanner num = new Scanner(System.in);
        System.out.println("Enter the number");

        int number = num.nextInt();

        if(number %2 ==0){
            System.out.println(number + " is even");
        } else{
            System.out.println(number + " is odd");
        }

       /* int a = num.nextInt();
        int b = num.nextInt();
        System.out.println("Value of a is: "+ a);
        System.out.println("Value of b is: "+ b);

        int even =
        System.out.println(even);
        */

    }
}
