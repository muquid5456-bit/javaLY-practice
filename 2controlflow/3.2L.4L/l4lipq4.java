//sum of digits of all numbers from 1 to n
import java.util.Scanner;
class l4lipq4 
{
 public static void main(String[]args)
 {
    Scanner pq=new Scanner (System.in);
    int n1 =pq.nextInt();//10
    int pluse=0;
    for(int i=0;i<=n1;i++)//true
    {
        pluse=pluse+i;
        System.out.println(i+ " --> " +pluse);
    }
 }   
}