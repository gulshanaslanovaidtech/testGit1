import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        System.out.println("N i daxil et");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(sumToN(n));
    }

    public static int sumToN(int n){
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
}
