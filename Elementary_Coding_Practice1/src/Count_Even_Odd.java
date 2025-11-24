import java.util.Scanner;

class Count_Even_Odd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int even = 0, odd = 0;

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            int n = sc.nextInt();

            if (n % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even Count: " + even);
        System.out.println("Odd Count: " + odd);
    }
}
