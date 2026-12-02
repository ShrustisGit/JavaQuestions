package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class LargestInRow {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Largest in row");
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array=new int[rows][cols];
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                array[i][j]=sc.nextInt();
            }
        }
        
        for(int i=0;i<array.length;i++){
            int largest=array[0][0];
            for(int j=0;j<array.length;j++){
                if(array[i][j]>largest){
                    largest=array[i][j];
                }
            }
            System.out.println("Largest from Row "+i+"- "+largest);
        }
        
    }
}
