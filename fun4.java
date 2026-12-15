
//given two intege n and r, find nCr, nCr=n!/r!(n-r)!.
import java.util.Scanner;
class fun4 {
    public static long ncr(long n, long r) {
        long copy1 = n;
        long copy2 = r;
        long mul1 = 1;
        long mul2 = 1;
        long minus = copy1 - copy2;
        long mul3 = 1;
        long ans1 = 0;
        long ans2 = 0;
        for (int i = 1; i <= copy1; i++) {
            mul1 = mul1 * i;
        }
        for (int j = 1; j <= copy2; j++) {
            mul2 = mul2 * j;
        }
        for (int k = 1; k <= minus; k++) {
            mul3 = mul3 * k;
        }
        ans1 = mul2 * mul3;
        ans2 = mul1 / ans1;
        System.out.println(ans2);
        return 0;
    }
    public static void main(String arg[]) {
        Scanner Scanner = new Scanner(System.in);
        long n = Scanner.nextLong();
        long r = Scanner.nextLong();
        ncr(n, r);
    }
}