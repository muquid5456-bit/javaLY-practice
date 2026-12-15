//1st line 1 7 space 1, 1 space 2 6 space 2 1 space,
import java.util.Scanner;
class nl3
{ 
    public static void main(String args[])
    {
        Scanner Scanner=new Scanner(System.in);
        int user=Scanner.nextInt();
        int copy=user;
        for(int i=1;i<=user;i++)
        {
            for(int j=1;j<=i-1;j++)
            {
                System.out.print(" ");
            }
            //for(int k=1;k<=1;k++)
            //{
                System.out.print(i);
            //}
            for(int l=1;l<=2*(copy-i)-1;l++)
            {
System.out.print(" ");
            }
            //for(int m=1;m<=1;m++)
            //{
            if(i!=user)
            {
                System.out.print(i);
            }
                //}
            System.out.println();
        }
          for(int i=1;i<=user-1;i++)
         {
             for(int j=1;j<=copy-i-1;j++)
             {
                 System.out.print(" ");
             }
              //for(int k=1;k<=1;k++)
              //{
                  System.out.print(i);
              //}
             for(int l=1;l<=2*i-1;l++)
             {
 System.out.print(" ");
             }
             //for(int m=1;m<=1;m++)
             //{
                 System.out.print(i);
             //}
             System.out.println();
         }
         Scanner.close();
    }
}