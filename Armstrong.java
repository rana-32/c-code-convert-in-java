
import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0, original = n;

        while(n > 0) {
            int d = n % 10;
            sum += d*d*d;
            n /= 10;
        }

        if(sum == original)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }
}
