import java.util.Scanner;

public class d2arr {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);

        System.out.println("enter the size of square matrix (n*n): ");
        int n=s.nextInt();

        int[][] matrix= new int[n][n];
        System.out.println("enter the elemnts of the matrix: ");

            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    System.out.println("element at (" + i +  ","+ j + "):");
                    matrix[i][j]=s.nextInt();
                }
            }
    }
    
}
