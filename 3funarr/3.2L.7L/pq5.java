//check if a element is present in array or not
import java.util.Scanner;
class pq5
{
    public static int element(int search,int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==search)
            {
            System.out.println(i);
            }
        }
        return 0;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int user=sc.nextInt();
        int search=sc.nextInt();
        int arr[]=new int[user];
        for(int i=0;i<user;i++)
        {
arr[i]=sc.nextInt();
        }
        element(search,arr);
    }
}