//max of 2 numbers
import java.util.Scanner;
class L1q5
{
    public static void main(String []args)
    {
        Scanner L1q5 =new Scanner (System.in);
        int a = L1q5.nextInt();
        int b = L1q5.nextInt();
        if (a>b)
        {
            System.out.println("a is maximum");
        }
        else
            System.out.println("b is maximum");
    }
}