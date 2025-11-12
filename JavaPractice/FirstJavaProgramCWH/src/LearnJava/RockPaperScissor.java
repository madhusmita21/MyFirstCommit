package LearnJava;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String[] args) {

        String[] gameOptions = {"Rock", "Paper", "Scissor"};

        Scanner sc = new Scanner(System.in);
        Random number = new Random(); // creating object to generate any random number
        System.out.println("Enter rock, paper, or scissors"); // for asking user to input

        String userChoice = sc.nextLine();
        String computerChoice = gameOptions[number.nextInt(3)]; //

    }

}
