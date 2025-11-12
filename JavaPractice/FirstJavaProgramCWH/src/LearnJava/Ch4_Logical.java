package LearnJava;

public class Ch4_Logical {
    public static void main(String[] args) {
        System.out.println("For logical AND...");
        boolean a = true;
        boolean b = false;
        /*if(a && b){ // && or logical & -it checks if both the condition are TRUE, then only return true otherwise for any other condition it will return false
            System.out.println("Y");
        }
        else{
            System.out.println("N");
        }*/

        System.out.println("For logical OR...");
        if(a || b){ // logical OR - it checks if any of the condition is TRUE it will return true
            System.out.println("Y");
        }
        else{
            System.out.println("N");
        }

        System.out.println("For Logical NOT...");

        System.out.println("Not(a) is");
        System.out.print(!a); // it returns opposite value for TRUE will return false and for FALSE will return TRUE
        System.out.println("Not(b) is");
        System.out.print(!b);
    }
}
