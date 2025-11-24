import java.util.Scanner;

public class Problem_06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Divisor");
        int M = sc.nextInt();

        System.out.println("Enter Dividend");
        int N = sc.nextInt();

        if(N == 0){
            System.out.println("M can't be zero");
        }
        else if(M % N == 0){
            System.out.println("N is Exact Multiple of M");
        }else{
            System.out.println("N is not exact Multiple of M");
        }
    }
}
