package LearnJava;

public class Ch2_OperatorPrecedence {
    public static void main(String[] args) {


        //Precedence & Associativity
        //int a = 6*5 - 34/2; // 1st 6*5 evaluted, then 34/3 evaluated, then result of both evaluated
        /*
        Highest precedence goes to * and /. They are evaluated on the basis of left to right associativity
        30 - 34/2
        30 - 17
        =13
         */
        //int b = 60/5 - 34*2; // According to associativity 60/5, then 34*2, then result of that
        /*
        =12 - 68
        =-56
         */
//        System.out.println(a);
//        System.out.println(b);

        //Quick Quiz
        int x = 6;
        int y = 1;
        int k = x * y/2; //L to R so X*2 i.e 6*1 = 6, then result of x*y/2 so 6/2 = 3
        System.out.println(k);

        int a = 5;
        int b = 1;
        int c =4;
        int g = (b*b) - 4*a*c/(2*a);
        System.out.println(g);

    }
}
