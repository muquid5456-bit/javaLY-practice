//    *****
//   *   *
//  *   *
// *   *
//*****
import java.util.Scanner;
class nl4
{
    public static void main(String[]args)
{
     Scanner Scanner=new Scanner(System.in);
     int user=Scanner.nextInt();
     for(int i=1;i<=user;i++)
     {
        for(int j=1;j<=user-i;j++)
        {
System.out.print(" ");
        }
        for(int k=1;k<=user;k++)
        {
            if(i==1 || i==user || k==1 || k==user)
            {
            System.out.print("*");
            }
            else
                {
System.out.print(" ");
            }
        }
        System.out.println();
     }
     Scanner.close();
}
}