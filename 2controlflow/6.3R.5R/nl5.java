import java.util.Scanner;
class nl5
{
    public static void main(String arg[])
    {
        Scanner Scanner=new Scanner(System.in);
int user=Scanner.nextInt();
int star=user;
int space=0;
        for(int i=1;i<=user;i++)
        {
            for(int j=1;j<=star;j++)
            {
                System.out.print("*");
            }
            for(int k=1;k<=space;k++)
            {
                System.out.print(" ");
            }
            for(int l=1;l<=star;l++)
            {
                System.out.print("*");
            }
            star=star-1;
            space=space+2;
            System.out.println();
        }
            for(int i=1;i<=user;i++)
        {
            for(int j=1;j<=star;j++)
            {
                System.out.print("*");
            }
            for(int k=1;k<=space;k++)
            {
                System.out.print(" ");
            }
            for(int l=1;l<=star;l++)
            {
                System.out.print("*");
            }
            star=star+1;
            space=space-2;
            System.out.println();
        }
        Scanner.close();
    }
}