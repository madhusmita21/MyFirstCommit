package LearnJava;

public class Ch4_Conditionals {
    public static void main(String[] args) {
       /* int age = 6;
        if (age>18){ //if condition under if statement is false then it goes into else
            System.out.println("Yes girl you can drive!");
        }else {
            System.out.println("No girl you can not drive!");
        }*/

        // Method 2
        int age = 18;
        boolean cond = (age==18);
        if(cond){
            System.out.println("Yes girl you can drive");
        }
        else{
            System.out.println("No girl you can not drive");
        }
    }
}
