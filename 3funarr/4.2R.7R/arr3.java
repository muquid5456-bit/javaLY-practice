//put even and odd elements of array in two separate array;
import java.util.Scanner;
class arr3
{
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        int user=sc.nextInt();
        int arr[]=new int[user];
        int even[]=new int[user];
        int odd[]=new int[user];
        int indexeven=0;
        int indexodd=0;
        for(int i=0;i<user;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int j=0;j<user;j++)
        {
            if(arr[j]%2==0)
            {
                even[indexeven]=arr[j];
                System.out.println("even : "+even[indexeven]);
                indexeven++;
            }
            else
            {
                odd[indexodd]=arr[j];
                System.out.println("odd  : "+odd[indexodd]);
                indexodd++;
            }
        }
    }
}