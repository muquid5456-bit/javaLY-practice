//daimond star pattern
import java.util.Scanner;
class pq4
{
public static void main(String args[])
{
Scanner Scanner=new Scanner(System.in);
int num=Scanner.nextInt();
int copy=num;
for(int i=1;i<=copy;i++)
{
for(int j=1;j<=copy-i;j++)
{
System.out.print(" ");
}
for(int k=1;k<=(2*i-1);k++)
{
System.out.print("*");
}
System.out.println();
}
 for(int l=copy-1;l>=1;l--)
     {
 for(int m=1;m<=copy-l;m++)
 {
     System.out.print(" ");
 }
 for(int n=1;n<=2 * l - 1;n++)
 {
     System.out.print("*");
 }
 System.out.println();
     }
Scanner.close();
}
}