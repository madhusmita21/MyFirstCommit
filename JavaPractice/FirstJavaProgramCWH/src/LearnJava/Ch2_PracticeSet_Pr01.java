package LearnJava;

// What will be the result of the following expression float a = 7/4 * 9/2
public class Ch2_PracticeSet_Pr01 {
    public static void main(String[] args) {

        float a = 7/4 * 9/2; // 4.0 because, As 7 and 4 both are integer then 7/4 will be 1 then 1*9=9 then 9/2 will be 4.5 but as it is the value of 2 integer so it will give 4.0
        System.out.println(a);

        float f = 7/4.0f * 9/2.0f; // 7.875 - we use 0.f because 7/4=1.75 is a float value and 1.75*9 = 15.75 this is also a float value and 15.75/2 = 7.875 which is a float value also
        System.out.println(f);


    }
}
