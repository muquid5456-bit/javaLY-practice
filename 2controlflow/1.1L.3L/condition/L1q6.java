//max of 3 numbers
import java.util.Scanner;
 class L1q6
 {
    public static void main (String[]args)
    {
        Scanner L1q6 = new Scanner (System.in);
        int a=L1q6.nextInt();
        int b=L1q6.nextInt();
        int c=L1q6.nextInt();
        if(a>b && a>c)
        {
            System.out.println("a is maximum");
        }
        else if(b>a && b>c)
        {
            System.out.println("b is maximum");
        }
        else
        {
            System.out.println("c is maximum");
        }
    }
 }