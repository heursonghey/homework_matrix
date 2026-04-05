import java.util.Scanner;


      import java.util.Scanner;import java.util.Scanner;

    public class ArrayPractice {
        public static void main(String[] args){
            System.out.println("Inputer the nnumber of row:");
            int row = new Scanner(System.in).nextInt();
            System.out.println("Input the number of column:");
            int col = new Scanner(System.in).nextInt();
            int [][] matrixA = new int [row][col];
            int [][] matrixB = new int[row][col];
            int [][] sum = new int [row][col];
            int [][] Subtraction = new int  [row][col];
            int [][] multiple = new int [row][col];
            int [][] transpose = new int [row][col];
            //input the matrixA

            for(int i = 0; i<row;i++){
                for(int j=0; j<col;j++){
                    System.out.print("Enter the elemnet of matrix A:"+"["+i+"]"+"["+j+"]");
                    matrixA [i][j]=new Scanner(System.in).nextInt();
                }
            }
            // input the matrix B
            for(int i=0; i<row;i++){
                for(int j = 0 ;j<col;j++){
                    System.out.print("Enter the element of matrixB:"+"["+i+"]"+"["+j+"]");
                    matrixB [i][j]= new Scanner(System.in).nextInt();

                }
            }
// print matrix
            System.out.println("ptint of the both matrix:");
            System.out.println("MatrixA:");
            for( int [] rr : matrixA){
                for( int r : rr){
                    System.out.print(r+"|");
                }
                System.out.println();
            }
            System.out.println("MatrixB:");
            for (int [] rr: matrixB){
                for(int r: rr){
                    System.out.print(r+"|");
                }
                System.out.println();
            }
            //sum matrix
            for(int i=0; i<row;i++){
                for(int j=0; j<col;j++){
                    sum[i][j] = matrixA[i][j] + matrixB[i][j];
                }
            }
            System.out.println("the result of summatrix:");
            for( int[] r: sum){
                for (int rr: r){
                    System.out.print(rr+"|");

                }
                System.out.println();

            }
            //Matrix Subtraction
            for(int i = 0 ; i<row; i++){
                for(int j = 0 ; j<col; j++){
                    Subtraction[i][j] = matrixA[i][j] - matrixB[i][j];
                }
            }
            System.out.println("the result of subtraction of matrix:");
            for( int[] r: Subtraction){
                for(int rr: r){
                    System.out.print(rr+"|");
                }
                System.out.println();
            }
            //multiple matrix
            for(int i = 0; i<row; i++){
                for(int j = 0 ; j<col;j++){
                    for(int k = 0 ; k<col; k++){
                        multiple[i][j] += matrixA[i][k] * matrixB[k][j];
                    }
                }
            }
            System.out.println("the multiple matrix:");
            for(int[] r: multiple ){
                for( int rr: r){
                    System.out.print(rr+"|");
                }
                System.out.println();
            }
//        transpose of matrixA
            System.out.println("transpose of matrixA:");
            for(int i = 0 ; i < row;i++){
                for(int j = 0 ; j<col; j++){
                    transpose[j][i] = matrixA[i][j];

                }
            }
            //print
            for(int [] r: transpose){
                for(int rr: r){
                    System.out.print(rr+"|");
                }
                System.out.println();
            }
            // transpose of matrixB
            System.out.println("transpose of matrixB:");
            for(int i = 0 ; i < row;i++){
                for(int j = 0 ; j<col; j++){
                    transpose[j][i] = matrixB[i][j];

                }
            }
            //print
            for(int [] r: transpose){
                for(int rr: r){
                    System.out.print(rr+"|");
                }
                System.out.println();
            }
        }
    }



