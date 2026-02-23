import java.util.Scanner;

public class IdentityMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        boolean identity = true;

        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++){
                a[i][j] = sc.nextInt();
                if(i == j && a[i][j] != 1) identity = false;
                if(i != j && a[i][j] != 0) identity = false;
            }

        if(identity)
            System.out.println("Identity matrix");
        else
            System.out.println("Not identity matrix");
    }
}