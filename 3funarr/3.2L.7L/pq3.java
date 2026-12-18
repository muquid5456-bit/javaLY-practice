import java.util.Scanner;
class pq3
{
    public static void main(String []arg)
    {
        Scanner Scanner=new Scanner(System.in);
        int user=Scanner.nextInt();
        int arr[]=new int[user];
        for(int i=0;i<user;i++)
        {
            arr[i]=Scanner.nextInt();
        }
        for(int j=0;j<user;j++)
        {
           // arr[i]=arr[i];
            System.out.println(arr[j]);
        }
    }
}