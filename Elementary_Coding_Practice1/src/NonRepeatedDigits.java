import java.util.*;

public class NonRepeatedDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int[] freq = new int[10];

        for(char c : s.toCharArray())
            freq[c - '0']++;

        int count = 0;
        for(int f : freq)
            if(f == 1) count++;

        System.out.println("Non-Repeated Digits = " + count);
    }
}
