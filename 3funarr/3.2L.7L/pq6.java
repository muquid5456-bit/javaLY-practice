//find maximum and minimum in a array
import java.util.Scanner;
class pq6
{
    public static int num(int user,int arr[],int max,int min)
    {
        int copy1=max;
        int copy2=min;
        for(int j=0;j<user;j++)
        {
            if(copy1<arr[j])
            {
                copy1=arr[j];
            }
        }
        System.out.println(copy1);
        for(int k=0;k<user;k++)
        {
            if(copy2>arr[k])
            {
                copy2=arr[k];
            }
        }
        System.out.println(copy2);
        return 0;
    }
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        int user=sc.nextInt();
        int arr[]=new int[5];
        for(int i=0;i<user;i++)
        {
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int min=arr[0];
        num(user,arr,max,min);
    }
    sc.close();
}