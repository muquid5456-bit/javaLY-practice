//insert element in array at a specific position
import java.util.Scanner;
class arr1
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
         int value=sc.nextInt();
         int index=sc.nextInt();
         int plus=user+1;
         int arr2[]=new int[plus];
         //arr2[index]=value;
        // int k=index-1;
         for(int j=0;j<plus;j++)
         {
if(j<index)
{
    System.out.println(arr2[j]=arr[j]);
         }
         else if(j==index)
            {
System.out.println(arr2[j]=value);
         }
         else
         {
            System.out.println(arr2[j]=arr[j-1]);
         }
    }
    sc.close();
}
}