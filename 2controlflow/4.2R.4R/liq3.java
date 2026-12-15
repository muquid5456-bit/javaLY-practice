//program to find armstrong number berween 1 to N
import java.util.Scanner;
class liq3
{
    public static void main(String[]args)
    {
        Scanner q3=new Scanner(System.in);
        int input=q3.nextInt();
        int copy=input;
        int count=0 ;
        int last=0;
        int num=0;
        while(copy>0)
        {
            count++;
            copy=copy/10;
        }
        copy=input;
        while(copy>0)
        {
            last=copy%10;
            int multi=1;
        for(int i=1;i<=count;i++)
        {
            multi=multi*last;
        }
        num+=multi;
        copy=copy/10;
    }
    if(num==input)
    {
        System.out.println("your number " +input+ " is a armstrong");
    }
    else
        {
  System.out.println("your number " +input+ " is not a armstrong");
    }
    copy=input;//1000
    // last=copy%10;
            int multi=1;
            int count=0;
     for(int i=1;i<=copy;i++)//t,
    {
          while(i>0)//t 
        {
            count++;//1
           i=i/10;//0
        }
       multi=multi*i;//0,
     //  i=i/10;//0
        System.out.println(i);//0
   // System.out.println("stop");
    //num+=multi;
    //    copy=copy/10;
    }
}
}



//paheli baat woh yeh ki yeh sab tune pahele nahi bola sab hojane ke baad bola our pahele jab mae pucha tab tu bola ki koi dikkaat nahi hongi aysa kuch nahi hota isliye mae yeh sab kiya warna yeh sab nahi karta bilkul bhi  mae aysa wysa kuch bhi tunr bola isliye kioya for example 1 insan mar gya jhoot our falstu bato se us ke marne ke baad tu bol mraha hai ki sorry mere se galti ho gai thi aysa hi tu mere sath kar raha hai अगर उस लैपटॉप पर कभी भी आपका कोई पुराना अकाउंट खुला था, तो मेटा का सिस्टम समझ जाता है कि यह वही हार्डवेयर है।, laptop par 1st time hi account banaya hu insta ka our 