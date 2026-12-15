//check whether year is leap yeat or not //nested if
import java.util.Scanner;
class pq2
{
    public static void main(String[]args)
    {
        Scanner pq=new Scanner(System.in);
        int n=pq.nextInt();
        if(n%4==0)
        {
            if(n%100==0)
            {
                if(n%400==0)
                {
                    System.out.println("leap; year");//2012, 2016,2004 leap year
                }
else
            {
            System.out.println("non leap year");//1700,1900
        } 
    }
else
        {
            System.out.println("non leap year");
        }
        }
        else
        {
            System.out.println("non leap year");
        }
    }
}