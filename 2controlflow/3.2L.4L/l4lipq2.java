//a sum of digits of a positive number.
import java.util.Scanner;
class l4lipq2
{
    public static void main(String[]args)
    {
        Scanner pq=new Scanner (System.in);
        int n1=pq.nextInt();
         int n3=0;
        while(n1>0)
        {
         int   n2=n1%10;
       n3=n3+n2;
            n1=n1/10;
           // System.out.print(n3);
        }
System.out.print(n3);
        }
    }
