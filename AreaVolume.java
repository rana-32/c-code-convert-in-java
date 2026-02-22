
import java.util.Scanner;

public class AreaVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r = sc.nextDouble();
        double area = 3.14 * r * r;

        double side = sc.nextDouble();
        double volume = side * side * side;

        System.out.println("Area = " + area);
        System.out.println("Volume = " + volume);
    }
}

