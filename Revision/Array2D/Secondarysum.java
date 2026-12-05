package JavaQuestions.Revision.Array2D;

import java.util.Scanner;

//sum of opposite daigonal 
public class Secondarysum {
    public static void main(String[] args) {
        System.out.println("Secondarysum");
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
        int n=array.length;
        for(int i=0;i<array.length;i++){ //rows
            for(int j=0;j<array.length;j++){ //cols
                if(j==(n-1-i)){    //(3-1-0)  
                    sum=sum+array[i][j];
                }
            }
        }
        System.out.println(sum);
    }
}
