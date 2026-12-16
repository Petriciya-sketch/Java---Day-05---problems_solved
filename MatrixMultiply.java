import java.util.Scanner;
class MatrixMultiply{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] mul = new int[2][2];

        System.out.println("Enter First Matrix:");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                a[i][j] = sc.nextInt();

            }
        }
        System.out.println("Enter Second Matrix:");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                b[i][j] = sc.nextInt();

            }
        }
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                mul[i][j] = 0;
                for(int k=0;k<2;k++){
                    mul[i][j] = mul[i][j] + a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("Multiplication Of Matrices:");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.println(mul[i][j] + "");

            }
            System.out.println();
        }
    }
}
