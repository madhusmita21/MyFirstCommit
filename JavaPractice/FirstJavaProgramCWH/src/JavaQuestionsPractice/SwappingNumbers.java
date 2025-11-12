package JavaQuestionsPractice;

//Swap Two Numbers
//a = 12 b = 21, c = a, 

public class SwappingNumbers {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("Before swapping:");
        System.out.println("a=" + a);
        System.out.println("b=" + b);

        System.out.println("After swapping:");

        int temp; //declaring a temporary variable as temp i.e. 3rd variable
        temp = a; // Assigning value of a to temp
        a = b; // giving the value of b to a
        b = temp;

        System.out.println("a=" + a);
        System.out.println("b=" + b);

        // Without temp variable

       /* System.out.println("Before swapping:");
        System.out.println("a=" + a);
        System.out.println("b=" + b);

        a = a-b; //-10
        b = a+b; //10
        a = b-a; //20

        System.out.println("After swapping:");
        System.out.println("a=" + a);
        System.out.println("b=" + b);*/

    }

}
