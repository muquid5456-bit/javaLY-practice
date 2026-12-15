import java.util.Scanner;
class pq2
{
    public static void main(String []arg)
    {
        Scanner Scanner=new Scanner(System.in);
        int size=Scanner.nextInt();
        int arr[]=new int[size];
        arr[0]=4;
        arr[1]=3;
        arr[2]=2;
        arr[3]=1;
        arr[4]=0;
        for(int i=0;i<size;i++)
        {
arr[i]=arr[i]+1;
        //}
        System.out.println(arr[i]);}
        // System.out.println(arr[1]);
        // System.out.println(arr[2]);
        // System.out.println(arr[3]);
        // System.out.println(arr[4]);
        // System.out.println(arr[5]);
    }
}