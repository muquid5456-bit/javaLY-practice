//daimond ly
import java.util.Scanner;
class pq5
{
public static void main(String args[])
{
Scanner Scanner=new Scanner(System.in);
int num=Scanner.nextInt();
int space=num-1;
int star=1;
for(int i=1;i<=num;i++)
{
     for(int j=1;j<=space;j++)
     {
        System.out.print(" ");
     }
        for(int k=1;k<=star;k++)
        {
            System.out.print("*");
        }
        space=space-1;
        star=star+2;
System.out.println();
     }
      space=1;
      star=star-4;
      for(int i=1;i<=num-1;i++)
      {
         for(int j=1;j<=space;j++)
         {
            System.out.print(" ");
         }
         for(int k=1;k<=star;k++)
         {
            System.out.print("*");
         }
         space=space+1;
         star=star-2;
         System.out.println();
      }

Scanner.close();
}
}