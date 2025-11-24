import java.util.Scanner;

public class Problem_05_Sum_of_Last_Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number:");
        int number1 = sc.nextInt();
        System.out.println("Enter the Second Number");
        int number2 = sc.nextInt();

        System.out.println("The sum of last digit of two number is:"+((number1%10)+(number2%10)));
    }
}
