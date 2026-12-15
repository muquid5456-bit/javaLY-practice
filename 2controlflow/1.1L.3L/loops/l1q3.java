import java.util.Scanner;
class l1q3
{
    public static void main (String []args)
    {
        Scanner l1=new Scanner (System.in);
        int n=l1.nextInt();
        if (n>10 && n<21) 
            {
            for(int n1=n;n>10;n=n-1)// for(int n1=n;n>10 && n<21;n=n+1/n++)
        {
            System.out.println(n);
        }
    }
        else
        {
            System.out.println("only 11 to 20");
        }
    }
}