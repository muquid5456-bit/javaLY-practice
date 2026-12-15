//convert number from binary to decimal
import java.util.Scanner;
class liq6
{
    public static void main(String[]args)
    {
        Scanner Scanner=new Scanner(System.in);
        int user=1010;
        int copy=user;
        int last=0;
        int pluse=0;
        int multi=1;
        while(copy>0)
      //  for(int i=0;i<copy;i++)//t/t/t/t/f
        {
         //    int last=0;
        last=copy%10;//0/1/0/1/
        copy=copy/10;//101/10/1/0
      //  last=copy;
        pluse=pluse+last*multi;//0/2/2/10
        //System.out.println(pluse);
        multi=multi*2;//2/4/8/16
        }
         System.out.println(pluse);//12
        Scanner.close();
    }
}