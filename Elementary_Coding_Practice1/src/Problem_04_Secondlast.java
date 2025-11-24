import java.util.Scanner;

public class Problem_04_Secondlast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find Second last digit of given number");
        int number = sc.nextInt();

        int num = number / 10;
        System.out.println("The Second last digit of given number is:"+num % 10);
    }
}
