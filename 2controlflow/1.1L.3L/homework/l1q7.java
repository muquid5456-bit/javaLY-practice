//program to find lcm of two numbers
import java.util.Scanner;
class l1q7
{
    public static void main(String[]args)
    {
        Scanner l1=new Scanner(System.in);
        int n1=l1.nextInt();
        int n2=l1.nextInt();
        int a = n1;
        int b = n2;
        while (n2!=0)
        {
            int n3=n1%n2;
            n1=n2;
            n2=n3;
        }
        int lcm=(a*b)/n1;
        System.out.println(lcm);
    }
}