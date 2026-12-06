package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class SumOf2Matrix {
    public static void main(String[] args) {
        System.out.println("Sum Of 2 Matrix");
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array1=new int[rows][cols];
        int[][] array2=new int[rows][cols];
        int[][] sum=new int[rows][cols];
        System.out.println("1st array");
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1.length; j++) {
                array1[i][j]=sc.nextInt();
    }
}
        System.out.println("2nd array");
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                array2[i][j]=sc.nextInt();
    }
}
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum[i][j] = array1[i][j] + array2[i][j];
    }
}       System.out.println("Sum of 2 Array");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print
                (sum[i][j]+" ");
            }System.out.println();
        }
            
        }
}
