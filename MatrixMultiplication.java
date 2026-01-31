import java.util.*;
public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the number of rows1");
        int rows1=in.nextInt();
        System.out.println("Enter the number of columns1");
        int cols1=in.nextInt();
        System.out.println("Enter the number of rows2");
        int rows2=in.nextInt();
        System.out.println("Enter the number of columns2");
        int cols2=in.nextInt();
        int[][] a=new int[rows1][cols1];
        int[][] b=new int[rows2][cols2];
        int[][] c=new int[rows1][cols2];
         System.out.print("Matrix1: ");
        for(int i=0;i<rows1;i++){
            for(int j=0;j<cols1;j++){
                a[i][j]=in.nextInt();
            }
        }
       System.out.print("Matrix2: ");
        for(int i=0;i<rows2;i++){
            for(int j=0;j<cols2;j++){
                b[i][j]=in.nextInt();
            }
        }
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b[i].length;j++){
                for(int k=0;k<a[i].length;k++){
                    c[i][j]+=(a[i][k]*b[k][j]);
                }
            }
        }
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b[i].length;j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
        
       

    }
}
