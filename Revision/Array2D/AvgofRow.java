package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class AvgofRow {
    public static void main(String[] args) {
        System.out.println("Avg of Row");
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array=new int[rows][cols];
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                array[i][j]=sc.nextInt();
            }
        }
        int row=rows;
        for(int i=0;i<array.length;i++){
            int sum =0;
            for(int j=0;j<array.length;j++){
                sum=sum+array[i][j];
            }
            int avg=sum/row;
            System.out.println("Avg of row" +i +" = "+avg);
        }
    }
}
