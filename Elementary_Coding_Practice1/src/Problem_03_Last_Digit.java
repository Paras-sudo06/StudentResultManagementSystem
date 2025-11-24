import java.util.Scanner;

public class Problem_03_Last_Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find last digit of given number");
        int number = sc.nextInt();
        System.out.println("The last digit of the number is:"+number % 10);
    }
}
