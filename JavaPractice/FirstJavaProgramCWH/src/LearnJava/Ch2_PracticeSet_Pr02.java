package LearnJava;

public class Ch2_PracticeSet_Pr02 {
    public static void main(String[] args) {
        // Write a Java Program to encrypt a grade by adding 8 to it. Decrypt it to show the correct grade

        char grade = 'B';
        // grade = grade + 8; // char + int = int
        grade = (char) (grade + 8); // type casting here coz want char value.When you assign a value of one primitive data type to another type.
        System.out.println(grade);

        //Decrypting the grade
        grade = (char) (grade - 8);
        System.out.println(grade);
    }
}
