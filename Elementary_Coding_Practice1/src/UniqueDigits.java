import java.util.*;

public class UniqueDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        long n = sc.nextLong();

        n = Math.abs(n); // handle negative numbers

        int[] freq = new int[10];   // frequency of each digit

        long temp = n;
        while (temp > 0) {
            int d = (int)(temp % 10);
            freq[d]++;
            temp /= 10;
        }

        int uniqueCount = 0;
        for (int f : freq) {
            if (f == 1) uniqueCount++;
        }

        System.out.println("Unique Digits = " + uniqueCount);
    }
}
