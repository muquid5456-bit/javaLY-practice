//print multiplication table of a given number
import java.util.Scanner;
class pq2
{
public static void main(String[]args)
{
    Scanner pq=new Scanner ( System.in);
    int n1=pq.nextInt();
    int n2=10;
    for(int i=1;i<=n2;i++)
    {
        System.out.println(n1*i);
    }
}
}