package JavaQuestions;

import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        System.out.println("AutomorphicNumber");

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int square = n * n;
        int temp = n;
        int divisor = 1;

        // Find 10, 100, 1000... based on number of digits
        while (temp > 0) {
            divisor = divisor * 10;
            temp = temp / 10;
        }
        System.out.println(divisor);
        System.out.println(temp);

        if (square % divisor == n) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not Automorphic Number");
        }

        sc.close();
    }
}