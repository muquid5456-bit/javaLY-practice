//program to find prime factors of a number.
import java.util.Scanner;
class liq4
{
   public static boolean isPrime(int num)
    {
        int count=0;
        for(int i=0;i<=num;i++)
        {
if(num%i==0)
{
    count++;
}
        }
        if(count==2)
        {
            return true;
        }
        else
            {
return false;
        }
    }
    public static void main(String[]args)
    {
        Scanner Scanner=new Scanner(System.in);
        int num=Scanner.nextInt();
        for(int i=2;i<num;i++)
        {
            if(num%i==0)
            {
                System.out.println(i);
            }
            else
            {
            }
        } 
        Scanner.close();
    }
}