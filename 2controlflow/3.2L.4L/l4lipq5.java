//infinite loop
import java.util.Scanner;
class l4lipq5
{
public static void main(String[]args)
{
 Scanner pq=new Scanner(System.in);
    int n=pq.nextInt();
    for(int i=0;n>0;i++)//int n=10;, forn(int i=0;i>=1;i++)
    {
        System.out.println(i);
       if(i==n)
            {
            break;// rukja bhai // continue; (skip line for example 10th line and jump next line and print)
            }
    }
}
}