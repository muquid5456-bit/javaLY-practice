//print all subarray of a diven array
import java.util.Scanner;
class arr2
{
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        int user=sc.nextInt();
        int arr[]=new int[user];
        for(int i=0;i<user;i++)
        {
             arr[i]=sc.nextInt();
        }
        for(int j=0;j<=user;j++)
        {
        for(int k=j;k<user;k++)
        {
System.out.println(arr[k]);
        }
    }
    }
}