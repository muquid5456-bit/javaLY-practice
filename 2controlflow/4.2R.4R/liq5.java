//print fibonaccin series upto n terms 
import java.util.Scanner;
class liq5
{
public static void main (String args [])
{
    Scanner Scanner=new Scanner(System.in);
    int user=Scanner.nextInt();
    int a=0;
    int b=1;
    user=user-2;
    System.out.println(0);
    System.out.println(1);
   // while(user>0)
   for(int i=0;i<=user;i++)
    {
        int c=a+b;
        a=b;
        b=c;
        System.out.println(c);
     //   user--;
    }
  /*for(int i=1;i<user;i++)
    {
         int c=a+b;
    a=b;
    b=c;
    System.out.println(c);
    }*/
    Scanner.close();
}
} 