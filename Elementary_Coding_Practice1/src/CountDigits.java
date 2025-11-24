import java.util.*;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        long n = sc.nextLong();

        int count = 0;
        do {
            count++;
            n /= 10;
        } while (n != 0);

        System.out.println("Total digits = " + count);
    }
}
