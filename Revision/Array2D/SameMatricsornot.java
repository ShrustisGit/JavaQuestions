package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

public class SameMatricsornot {
    public static void main(String[] args) {
        System.out.println("Same Matrics or Not");
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] array=new int[rows][cols];
        int[][] array2=new int[rows][cols];
        boolean same=false;
        System.out.println("1st array");
        for(int i=0;i<array.length;i++){
            for(int j =0;j<array.length;j++){
                array[i][j]=sc.nextInt();
            }
        }
        System.out.println("2nd Array");
        for(int i=0;i<array2.length;i++){
            for(int j =0;j<array2.length;j++){
                array2[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<array2.length;i++){
            for(int j =0;j<array2.length;j++){
                if(array[i][j] == array2[i][j]){
                    same=true;
                }
            }
        }
        if(same){
            System.out.println("Both Matrics are same");
        }
        else{
            System.out.println("Both Matrics are not same");
        }
    }
}
