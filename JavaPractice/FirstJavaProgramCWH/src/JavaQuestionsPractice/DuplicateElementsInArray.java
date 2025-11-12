package JavaQuestionsPractice;

//Find duplicate elements in an array.

import java.util.HashSet;

public class DuplicateElementsInArray {
    public static void main (String[] args){
        int [] numbers = {1,2,3,3,4,5,6,6,7,8,8,9}; //array declaration
        System.out.println("Duplicate elements in the array : ");
        findDuplicates(numbers);
    }
    public static void findDuplicates(int [] arr){
        HashSet<Integer> seen = new HashSet<>(); // keep track of numbers already encountered in the array
        HashSet<Integer> duplicates = new HashSet<>(); //store only the numbers that appear more than once

        for(int num: arr){
            if(!seen.add(num)) //If the number is already seen→ it's a duplicate.
                duplicates.add(num); //adds the duplicate number to the duplicate set
        }

        for(int dup: duplicates) { //loop to print each unique duplicate found
            System.out.println(dup);
        }





    }
}
