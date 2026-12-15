//program to check whether a number is neagative, positive or zero
import java.util.Scanner;
class l1q1
{
    public static void main(String[]args)
    {
        Scanner l1=new Scanner(System.in);
        int n=l1.nextInt();
        if(n<=-1)
        {
            System.out.println("red alert : "+n);
        }
        else if(n==0)
        {
            System.out.println("yellow : "+n);
        }
        else
        {
            System.out.println("green : "+n);
        }
    }
}