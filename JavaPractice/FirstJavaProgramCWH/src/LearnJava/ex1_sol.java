package LearnJava;


//Write a program to calculate percentage of a given student in CBSE board exam.
// His marks from 5 subjects must be taken as input from the Keyboard. (mares are out of 100).

import java.util.Scanner;

public class ex1_sol {
    public static void main(String[] args) {

        Scanner marks = new Scanner(System.in);
        System.out.println("Enter marks secured in Math");
        int maths = marks.nextInt();

        System.out.println("Enter marks secured in English");
        int english = marks.nextInt();

        System.out.println("Enter marks secured in Physics");
        int physics = marks.nextInt();

        System.out.println("Enter marks secured in Chemistry");
        int chemistry = marks.nextInt();

        System.out.println("Enter marks secured in History");
        int history = marks.nextInt();

        int totalMarks = maths + english + physics +chemistry + history;
        System.out.println("Total marks secured in 5 subjects" + totalMarks);

        /*int totalMarksPercentageSecured = totalMarks/500; // this is incorrect as  integer division — meaning if totalMarks is 489, dividing by 500 will give you 0, because both operands are integers. You lose the decimal value entirely.
        System.out.println("Total percentage secured is" + totalMarksPercentageSecured);*/

        float percentage = (totalMarks / 500.0f)*100;
        System.out.println("Percentage secured is " + percentage);
    }
}
