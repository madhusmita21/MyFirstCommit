package LearnJava;

public class Ch3_StringMethods {
    public static void main(String[] args) {

        String name = "Harry";
        //System.out.println(name);
       /* int value = name.length(); //it returns length of the string that assign to name here. And as it returns the value in integer type we use data type as int value
        System.out.println(value);*/

       /* String lowercaseString = name.toLowerCase();
        System.out.println(lowercaseString);

        String uppercaseString = name.toUpperCase();
        System.out.println(uppercaseString);

        String nonTrimmedString = "     Harry      ";
        System.out.println(nonTrimmedString);

        String trimmedString = nonTrimmedString.trim();// Trimming the above declared assigned value to nonTrimmedString variable directly
        System.out.println(trimmedString);*/

       /* System.out.println(name.substring(1)); //The substring will return, starts from index 1 to last index
        System.out.println(name.substring(1,4)); //The substring will return, starts from index 1, but not include the character of index 4
        System.out.println(name.substring(0,5));//It is redundant coz it returns complete declared String, hence doesn't require to pass the mentioned value
        System.out.println(name.replace('r','p')); // It replaces r character with character p in the string
        System.out.println(name.replace("rry", "ier")); // It replaces string rry with string ier.
        System.out.println(name.replace("r","ier")); // It replaces r with ier
        System.out.println(name.startsWith("Par")); //returns boolean value by checking string starts with given value or not
        System.out.println(name.endsWith("Har"));*/

        System.out.println(name.charAt(2)); // it returns the character present on the given index value here at index 2 r is present

//        String modifiedName = "Harryrrylusi";
//        System.out.println(modifiedName.indexOf("rry"));
//        System.out.println(modifiedName.indexOf("rry234567")); //-1 as it doesn't find any string mentioned i.e. rry234567
//        System.out.println(modifiedName.lastIndexOf("rry", 4)); // it starts search for the string from given index

//          System.out.println(modifiedName.lastIndexOf("lu", 8));// it returns by calculating first no of index given from left side i.e. 0 and search the index value between the given index i.e. index 0 H to till index 8 i.e. "l" and if fount it ll return that place index value

        System.out.println(name.equals("Harry"));//it returns value by checking exact string with exact case of letter
        System.out.println(name.equalsIgnoreCase("harRy"));//it returns by checking exact string value without checking case of letter

        System.out.println("I am escape sequence \" double quote");

    }
}
