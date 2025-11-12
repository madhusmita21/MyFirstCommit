package JavaQuestionsPractice;

//Find the Largest Among Three Numbers

public class CheckLargestNumber {
    public static void main(String[] args) {

        int x = 80;
        int y = 90;
        int z = 40;

        //Approach 1
       /* if (x>y && y>z){ //&& : short circuit operator that means both left and right side condition should satisfy
            System.out.println("x is the greatest");
        } else if (y>z){
            System.out.println("y is greatest");
        } else{
            System.out.println("z is greatest");
        }*/

        //Approach 2
        if (x>=y) {
            if (x >= z) {
                System.out.println("X is greater number");
            } else {
                System.out.println("z is greater number");
            }
        }
        else{
            if(y>=z){
                System.out.println("y is greater number");
            }
            else{
                System.out.println("z is greater number");
            }
        }
    }
}
