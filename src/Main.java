import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(); // نقرأ العدد (ممكن يكون كبير)

        long result;
        if (n % 2 == 0) {
            result = n / 2;
        } else {
            result = -((n + 1) / 2);
        }

        System.out.println(result);
    }
}
