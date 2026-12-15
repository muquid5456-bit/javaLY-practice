
// step 1 import scanner class 
import java.util.Scanner;

class Two {
    public static void main(String args[]) {
        // step 2 create object of scanner class
        // clsaaname objname =m classname ();
        Scanner in = new Scanner(System.in);

        /*
         * //step 3 function call to input the number
         * int a = obj.nextInt();
         * System.out.println( a );
         * long b = obj.nextLong();
         * System.out.println(b);
         * 
         * // a + b
         * long sum = a + b;
         * System.out.println("Sum: " + sum);
         */

        int a = in.nextInt();
        float b = in.nextFloat();
        long c = in.nextLong();
        double d = in.nextDouble();
        boolean e = in.nextBoolean();
        in.nextLine(); // consume end-of-line left after nextBoolean()
        String f = in.nextLine();
        String g = in.nextLine();
        
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);

    }
}