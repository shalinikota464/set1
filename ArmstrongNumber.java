
import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;
        int digits = 0;
        int sum = 0;

        int t = n;

        while (t > 0) {
            digits++;
            t = t / 10;
        }

        t = n;

        while (t > 0) {
            int digit = t % 10;
            sum += Math.pow(digit, digits);
            t = t / 10;
        }

        if (sum == temp)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }
}
