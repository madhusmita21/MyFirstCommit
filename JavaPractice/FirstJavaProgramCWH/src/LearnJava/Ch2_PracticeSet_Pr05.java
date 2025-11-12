package LearnJava;

//Find the value of the following expression: int x = 7, int a = 7*49/7 + 35/7, value of a?

public class Ch2_PracticeSet_Pr05 {
    public static void main(String[] args) {

        int x = 7;
        int y = 49;
        int z = 35;

        int a = (x*y/x) + (z/x); // 54 ( Operator * and / have same precedence so after multiplication and the division, addition will happen
        System.out.println(a);

    }
}
