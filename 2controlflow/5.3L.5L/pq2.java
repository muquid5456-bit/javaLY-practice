//input rows 5 rhombus pattern
import java.util.Scanner;
class pq2
{
    public static void main(String args[])
{
    Scanner pq=new Scanner(System.in);
    int user=pq.nextInt();
    for(int i=1;i<=user;i=i+1) 
    {
        for(int j=1;j<=i-1;j=j+1)
        {
            System.out.print(" ");
        }
        for(int k=1;k<=user;k=k+1)
        {
            System.out.print("*");
        }
    System.out.println();
    }
    pq.close();
}
}