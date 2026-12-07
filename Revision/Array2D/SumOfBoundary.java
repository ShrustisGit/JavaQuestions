package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class SumOfBoundary {
    public static void main(String[] args) {
        System.out.println("SumOfBoundary");
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array=new int[rows][cols];
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                array[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                if(i == 0 || j == 0 || i == rows-1 || j == cols-1)
                {
                    sum=sum+array[i][j];
                }
            }
        }
        System.out.println( "Sum of Boundary : "+sum);
    }
}
