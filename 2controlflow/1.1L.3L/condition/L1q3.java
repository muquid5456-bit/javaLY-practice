//if else if
import java.util.Scanner;
class L1q3
{
    public static void main (String []args)
    {
Scanner L1q3 =new Scanner (System.in);
System.out.println("enter a number only 1 to 7");
int n=L1q3.nextInt();
if (n==1)
{
    System.out.println("monday");
}
else if(n==2)
{
    System.out.println("tuesday");
}
else if(n==3)
{
    System.out.println("wednesday");
}
else if(n==4)
{
    System.out.println("thurseday");
}
else if(n==5)
{
    System.out.println("friday");
}
else if(n==6)
{
    System.out.println("saturday");
}
else if(n==7)
{
    System.out.println("sunday");
}
else
System.out.println("please enter a only 1 to 7 numbers");

    }
}