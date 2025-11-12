package LearnJava;

public class Ch2_Operators {
    public static void main(String[] args){
//
//        //1.Arithmatic Oprator
//        int a = 4;
//        int b = 6 +a; // in b continer 6+a value will be store
//        System.out.println(b);

//        int a = 4;
//        int b = 6 % a; //Modulo  operator (means if you are dividing 6 by 4 then what will be the reminder
//        System.out.println(b);
        //4.8%1.1 -->Returns Decimal reminder


        //2.Assignment Operator
        int a = 4;
        int b = 9; // value of b is 9
        b +=3; // assign 9+3 to b, that means add 3 to b
        System.out.println(b);

        //3.Comparision Operator
        System.out.println(64<6); //Comparision operator

        //4.Logical operators
        System.out.println(64>5 && 64>8); //&& operator does not return true until all the conditions are true
        System.out.println(64>5 && 64<8);
        System.out.println(64>5 || 64>8); //it will return true if any of the condition will true
    }
}
