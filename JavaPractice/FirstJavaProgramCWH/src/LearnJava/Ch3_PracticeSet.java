package LearnJava;

public class Ch3_PracticeSet {
    public static void main(String[] args) {

        //Problem 1: Convert String to lower case not print
        String phrase = "I Am Being Very Good At Java Coding";
        phrase = phrase.toLowerCase();
        System.out.println(phrase);

        // Problem 2: Replace space with underscores
        String text = "I Am Blessed";
        text =  text.replace(" ", "_"); // By declaring text i updating variable completely
        System.out.println(text);

        //Problem 3: Letter Template
        String letter = "Dear <|name|>, Thanks a lot!"; // here letter refers to declared string
        letter = letter.replace("<|name|>","Madhusmita"); // Letter refers new string that generated after replace
        System.out.println(letter);

        //Problem 4: Detect double and triple space in a String
        String myString = "This String contains  double and   triple spaces";
        System.out.println(myString.indexOf("  "));
        System.out.println(myString.indexOf("   ")); // if -1 returns then no double space present

        //Problem 5: Escape Sequence character
        String myLetter = "Dear Harry, This Java Course is nice. Thanks!";
        System.out.println(myLetter);
        String myLetter1 = "Dear Harry, \n\t This Java Course is nice. \n\t Thanks!";
        System.out.println(myLetter1);

        
    }
}
