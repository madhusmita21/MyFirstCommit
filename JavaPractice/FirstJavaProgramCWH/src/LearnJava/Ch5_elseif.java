package LearnJava;

import java.util.Scanner;

public class Ch5_elseif {
    public static void main(String[] args) {
        char var = 'r'; // here var variable we can take any data type like integer,characters or Strings in Java

        switch (var){ // if any case get matched then all case will print if we not use break
            case 'c':
                System.out.println("You are going to become an Adult!");
                break;
            case 'r':
                System.out.println("You are going to join a job!");
                break;
            case 'd':
                System.out.println("You are going to get retired");
                break;
            default:
                System.out.println("Enjoy your Life!");


        }
        System.out.println("Thanks for using my Java code");

       /*
        int age;

        System.out.println("Enter your age");

        Scanner sc = new Scanner(System.in);
        age = sc.nextInt(); // Given age value will store in this mentioned age variable

       if(age>56){
            System.out.println("You are experienced");
        } else if (age>46) {
            System.out.println("You are semi-experienced");
            
        } else if (age>36) {
            System.out.println("You are semi-semi-experienced");
        }
        else {
            System.out.println("You are not experienced");
        }*/


    }
}
