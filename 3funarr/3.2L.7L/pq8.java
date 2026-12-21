//Given an array nums containing n distinct numbers in the range [0, n], return the only number in the 
//range that is missing from the array.
import java.util.Scanner;
class pq8
{
    public static void main(String arg[])
    {
    Scanner sc=new Scanner(System.in);
    int user=sc.nextInt();
    int arr[]=new int[5];
    for(int i=0;i<user;i++)
    {
        arr[i]=sc.nextInt();
    }    
    for(int j=0;j<user;j++)
    {
        if(arr[j]==0)
        {
            System.out.println(j);
        }
    }
    }
    sc.close();
}