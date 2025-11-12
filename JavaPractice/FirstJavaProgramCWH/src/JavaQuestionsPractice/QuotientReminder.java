package JavaQuestionsPractice;


//Compute Quotient and Remainder

public class QuotientReminder {
    public static void main(String[] args) {

        int dividend = 17;
        int divisor = 5;

        int quotient = dividend / divisor;
        int reminder = dividend % divisor; //% is the modulus operator and it gives the reminder part of the division
        System.out.println("Quotient =" + quotient);
        System.out.println("Reminder =" + reminder);
    }
}
