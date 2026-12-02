package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class PosofMax {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Pos of max number");
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array=new int[rows][cols];
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                array[i][j]=sc.nextInt();
            }
        }
        int max=array[0][0];
        int row=0;
        int col=0;
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                if(array[i][j]>max){
                    max=array[i][j];
                    row=i;
                    col=j;
                }
            }
        }
        System.out.println("Max is "+max+" At Pos = "+row +" "+col);
        System.out.println();
        
    }
}
