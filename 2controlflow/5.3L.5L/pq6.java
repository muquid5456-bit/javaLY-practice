//discussion on the pattern 1,22, 33/ 1, 12, 123, / 1, 21, 321/ 5, 44, 333,
import java.util.Scanner;
class pq6
{
    public static void main(String []args)
    {
        Scanner Scanner=new Scanner(System.in);
        int user=Scanner.nextInt();
        int copy=user;
for(int i=1;i<=user;i++)
{
    for(int j=i;j>=1;j--)//i
    {
        System.out.print(j);
    }
   // copy=copy-1;
    System.out.println();
}
Scanner.close();
    }
}