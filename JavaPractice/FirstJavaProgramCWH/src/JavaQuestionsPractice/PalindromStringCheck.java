package JavaQuestionsPractice;

//Write a method to check if a string is a palindrome.
public class PalindromStringCheck {
    /*public static void main(String[] args){
        String str = "madam";
        System.out.println(ispalindrom(str));
    }
static boolean ispalindrom(String str){
        int start = 0;
        int end = str.length()-1;

        while(start < end){
            if(str.charAt(start) != str.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }*/

// Write a method to check if a string is a palindrome by replacing chars to lowercase

    public static void main(String[] args) {

        String str = "madam";
        System.out.println(ispalindrom(str));
    }

    static boolean ispalindrom(String str) {// method to check if the string is palindrom

        //Removing non-alphanumeric characters and converting to lowercase for a case-insensitive comparison
        String cleanedString = str.replaceAll("[^a-zA-Z0-9]", " ").toLowerCase();

        int left = 0;
        int right = cleanedString.length() - 1;

        while (left < right) {
            if (cleanedString.charAt(left) != cleanedString.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }
return true;

}
}
