package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class SumOfCol {
    public static void main(String[] args) {
        System.out.println("SumOfCol");
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array=new int[rows][cols];
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                array[i][j]=sc.nextInt();
            }}
        for(int j=0;j<array.length;j++){
            int sum=0;
            for(int i=0;i<array.length;i++){
                sum=sum+array[i][j];
            }
            System.out.println("Sum of col "+j+"= "+sum);
        }
    }
}
