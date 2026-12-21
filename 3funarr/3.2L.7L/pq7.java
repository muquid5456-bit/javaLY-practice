//check if arary is sorted or not
import java.util.Scanner;
class pq7
{
    public static boolean sorted(int user,int arr[])
    {
        int copy=user;
        for(int j=1;j<copy;j++)
        {
            if(arr[j-1]>=arr[j])
            {
                System.out.println("false");
                return false;
            }
        }
        return false;
    }
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        int user=sc.nextInt();
        int arr[]=new int[user];
        for(int i=0;i<user;i++)
        {
            arr[i]=sc.nextInt();
        }
        sorted(user,arr);
    }
    sc.close();
}