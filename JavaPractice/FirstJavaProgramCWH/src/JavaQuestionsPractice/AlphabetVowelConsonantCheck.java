package JavaQuestionsPractice;

import java.util.Scanner;

//Check Whether an Alphabet is Vowel or Consonant

public class AlphabetVowelConsonantCheck {
    public static void main(String[] args) {

       /* Scanner alphabet = new Scanner(System.in);
        System.out.println("Enter an Alphabet");*/

        char ch = 't';

        //Approach 1
        if ( ch =='a' || ch =='e' || ch == 'i' || ch == 'o' || ch == 'u'){
            System.out.println(ch + " is vowel");
        }else{
            System.out.println(ch + " is constant");
        }

        //Approach 2
        // Using switch-case

        switch (ch){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(ch + " is a vowel");
                break;

            default:
                System.out.println(ch + " is a constant");
        }

    }
}
