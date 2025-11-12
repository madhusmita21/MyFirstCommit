package LearnJava;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Ch4_PracticeSet {
    public static void main(String[] args) {

        //Question 1

       /* int a = 10;
        if(a=11){ //as 11 is integer type it will throw error because = is assigned operator
            System.out.println("I am 11");
        }else
            System.out.println("I am not 11");*/

        //Question 2
      /*  byte m1, m2, m3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks in Physics");
        m1 = sc.nextByte();

        System.out.println("Enter your marks in Chemistry");
        m2 = sc.nextByte();

        System.out.println("Enter your marks in Mathematics");
        m3 = sc.nextByte();

        float average = (m1+m2+m3)/3.0f; //dividing integer with float to get correct average value of 3 subjects
        System.out.println("Your passing percentage is: " + average);

        if (average>=40 && m1>=33 && m2>=33 && m3>=33){
            System.out.println("Congratulations! You are pass");

        }else
            System.out.println("Sorry, You are fail. Please try again");*/


        //Question 3
       /* Scanner sc = new Scanner(System.in);
        System.out.println("Enter your income in Lakhs per annum");
        float tax = 0;
        float income = sc.nextFloat();
        if(income<=2.5){
            tax = tax + 0;

        }
        if(income>2.5f && income<=5f){
            tax = tax + 0.05f * (income - 2.5f);
        } else if (income>5f && income<=10f) {
            tax = tax + 0.05f * (5.0f - 2.5f);
            tax = tax + 0.2f * (income - 5f);

        } else if (income>10f) {
            tax = tax + 0.05f * (5.0f - 2.5f);
            tax = tax + 0.2f * (10.0f - 5.0f);
            tax = tax + 0.3f * (income - 10.0f);
            
        }
        System.out.println("The total tax paid by the employee " + tax);
*/

        //Question 4

        /*Scanner sc = new Scanner(System.in);
        System.out.println("Enter your day number");

        int day = sc.nextInt();

        switch(day){
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");

        }*/

        //Question 5
        /*Years divisible by 4 → leap year ✅
          But if divisible by 100 → not a leap year ❌
          Unless also divisible by 400 → leap year ✅*/

        /*Scanner sc = new Scanner(System.in);
        System.out.println("Enter year");
        int year = sc.nextInt();

        if (year % 4 == 0 && year % 4 != 100 || year % 400 == 0){
            System.out.println("It is a leap year");
        } else {
            System.out.println("This is not a leap year");
            
        }*/

        //Question 6

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter website");
        String website = sc.next();

        if(website.endsWith(".org")){
            System.out.println("This is an organisation website");
        } else if (website.endsWith(".com")) {
            System.out.println("This is a commercial website");
            
        } else if (website.endsWith(".in")) {
            System.out.println("This is an indian website");

        }


    }
}
