package LearnJava;

public class Ch2_ResultingDataTypes {
    public static void main(String[] args) {

//        byte x = 5;
//        int y = 6;
//        short z = 8;
//        int a = y + z;
//        float b = 6.54f + x;
//        System.out.println(b);

        //Increment and Decrement Operators
        int i = 56;
       // int b = i++; //first b is assigned i then i is incremented i.e b = 56, then i++ will be 57

        int j = 67;
        int c = ++j;// first j will increment then c is assigned that means first j will 68 then c=j i.e c = 68

        System.out.println(i++); //Use i first then increment
        System.out.println(i);
        System.out.println(++j); //first increment then use
        System.out.println(j);

        int y = 7;
        System.out.println(++y * 8);

        char ch = 'a';
        System.out.println(++ch);

       /* int a = 10;
        int b = a++;
        System.out.println(b); //10
        System.out.println(a); // 11

        int a1 = 10;
        int b1 = ++a1;
        System.out.println(b1); // 11
        System.out.println(a1); //11*/
    }
}
