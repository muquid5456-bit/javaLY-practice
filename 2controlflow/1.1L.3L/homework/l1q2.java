//program to check whether a number is divisible by 5 and 11 or not
import java.util.Scanner;
class l1q2
{
    public static void main(String[]args)
{
    Scanner l1=new Scanner(System.in);
    int n=l1.nextInt();
    if(n%5==0 && n%11==0)
    {
        System.out.println(n+"divisible");
    }
    else
    {
        System.out.println(n+"indivisible");
    }
}
}