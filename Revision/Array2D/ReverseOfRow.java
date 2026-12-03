package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class ReverseOfRow {
    public static void main(String[] args) {
        System.out.println("Reverse Row");
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array=new int[rows][cols];
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                array[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<array.length;i++){
            for(int j=array.length-1;j>=0;j--){
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }

    }
}
