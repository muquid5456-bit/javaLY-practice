import java.util.Scanner;
class pq4
    {
    public static void f1()
    {
        f3();
       System.out.println("1");
    }
        public static void f2()
        {
            f1();
        System.out.println("2");
        return;
    }
    public static void f3()
    {
        System.out.println("3");
    }
    public static void main(String arg[])
    {
        f2();
        System.out.println("hello");
    }
}