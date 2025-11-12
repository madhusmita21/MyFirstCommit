package JavaQuestionsPractice;

// Find the nth Fibonacci number ( which number will occur of fibonacci series at nth position

import java.util.Scanner;

public class FibonacciSeries {
    /*public static void main(String[] args) {

        int n = 10; // we will check 10th fibonacci number
        int result = findFibonacci(n); // calls findFibonacci method with (n) value and stores result
        System.out.println("Fibonacci no at position" + n + "is: " + result);
    }
    public static int findFibonacci(int n){
        if(n<=1) {
            return n;  //If n is 0 or 1, return n directly (F(0)=0, F(1)=1)
        }
        int prev = 0; //F (0)
        int curr = 1; //F(1)

        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
        }*/

//Print all Fibonacci numbers up to n

   /* public static void main (String[] args){
        int n = 100;
        printFibonacciUptoN(n);

    }

    public static void printFibonacciUptoN(int n){
        int a = 0, b = 1;

        System.out.println("Fibonacci numbers upto" + n + "is: ");

        while (a<=n){
            System.out.println(a + " ");

            int next = a + b;
            a = b;
            b = next;
        }



    }*/

//Check if a Number is Fibonacci

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to check if it is a fibonacci number: ");

        int num = sc.nextInt();

        if(isfabonacci(num)){
            System.out.println(num + "is a fibonacci number");
        } else {
            System.out.println(num + "is not a fibonacci");
        }
        sc.close();
    }
    public static boolean isfabonacci(int n){
        return isPerfectSquare(5 * n * n + 4) || isPerfectSquare(5 * n * n -4);
    }

    public static boolean isPerfectSquare(int x) {
        int s = (int) Math.sqrt(x);
        return s * s == x;
    }

    }

