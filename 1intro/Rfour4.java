import java.util.Scanner;
class Rfour4 {
    public static void main(String[] args) {
        Scanner Rfour = new Scanner(System.in);
        int l = Rfour.nextInt();
        int b = Rfour.nextInt();
        System.out.println("area is " + (l * b));
        System.out.println("perimeter is " + (2 * (l + b)));
    }
}