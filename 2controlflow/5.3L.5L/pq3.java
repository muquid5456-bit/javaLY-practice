//input rows 5 rhombus pattern
import java.util.Scanner;
class pq3
{
    public static void main(String args[])
    {
        Scanner Scanner=new Scanner(System.in);
        int num=Scanner.nextInt();
        int copy=num;
        for(int i=copy;i>0;i--)
        {
            for(int loop=i;loop>0;loop--)
            {
                System.out.print(" ");
            }
 for(int j=1;j<=num;j++)
  {   
            System.out.print("*");
        }
        System.out.println();
    }
    Scanner.close();
    }
}






// for(int l = copy - 1; l >= 1; l--)
// {
//     for(int m = 1; m <= copy - l; m++) // spaces ke liye
//     {
//         System.path.print(" "); // ya jo bhi tera space ka logic hai
//     }
//     for(int n = 1; n <= (2 * l - 1); n++) // stars ke liye
//     {
//         System.out.print("*");
//     }
//     System.out.println();
// }