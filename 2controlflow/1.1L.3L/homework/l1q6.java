//program to find hcf(gcd) of 2 numbers.
import java.util.Scanner;
class l1q6
{
    public static void main(String[]args)
    {
        Scanner l1=new Scanner(System.in);
        int n1=l1.nextInt();//10
        int n2=l1.nextInt();//20
       while(n2!=0)
       {
        int n3=n1%n2;
        n1=n2;
        n2=n3;
    }
    System.out.println(n1);
}
}